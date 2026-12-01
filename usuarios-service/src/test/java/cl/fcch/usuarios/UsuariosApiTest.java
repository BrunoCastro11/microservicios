package cl.fcch.usuarios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testusuarios")
@AutoConfigureMockMvc
class UsuariosApiTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    private String body(Object o) throws Exception { return json.writeValueAsString(o); }

    @Test
    void loginDemoCorrecto() throws Exception {
        mvc.perform(post("/api/usuarios/login").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("correo", "docente.demo@gmail.com", "contrasena", "docente123"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rol").value("DOCENTE"))
                .andExpect(jsonPath("$.contrasena").doesNotExist());
    }

    @Test
    void loginContrasenaIncorrecta() throws Exception {
        mvc.perform(post("/api/usuarios/login").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("correo", "docente.demo@gmail.com", "contrasena", "mala123"))))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errores.contrasena").value("Contraseña incorrecta"));
    }

    @Test
    void loginCorreoInexistente() throws Exception {
        mvc.perform(post("/api/usuarios/login").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("correo", "nadie@gmail.com", "contrasena", "123456"))))
                .andExpect(status().isNotFound());
    }

    @Test
    void registroValidaYRechazaDuplicado() throws Exception {
        Map<String, String> nuevo = Map.of("nombre", "Ana Perez", "correo", "ana.test@gmail.com", "contrasena", "clave123", "rol", "DOCENTE");
        mvc.perform(post("/api/usuarios").contentType(MediaType.APPLICATION_JSON).content(body(nuevo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
        mvc.perform(post("/api/usuarios").contentType(MediaType.APPLICATION_JSON).content(body(nuevo)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errores.correo").exists());
    }

    @Test
    void registroConDatosInvalidos() throws Exception {
        Map<String, String> malo = Map.of("nombre", "A", "correo", "x@hotmail.com", "contrasena", "123", "rol", "ADMIN");
        mvc.perform(post("/api/usuarios").contentType(MediaType.APPLICATION_JSON).content(body(malo)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.correo").exists())
                .andExpect(jsonPath("$.errores.contrasena").exists())
                .andExpect(jsonPath("$.errores.nombre").exists())
                .andExpect(jsonPath("$.errores.rol").exists());
    }

    @Test
    void actualizarYEliminar() throws Exception {
        String res = mvc.perform(post("/api/usuarios").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("nombre", "Luis Soto", "correo", "luis.test@gmail.com", "contrasena", "clave123", "rol", "INSTRUCTOR"))))
                .andReturn().getResponse().getContentAsString();
        long id = json.readTree(res).get("id").asLong();

        mvc.perform(put("/api/usuarios/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("nombre", "Luis Soto Rojas"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Luis Soto Rojas"));

        mvc.perform(delete("/api/usuarios/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/usuarios/" + id)).andExpect(status().isNotFound());
    }
}
