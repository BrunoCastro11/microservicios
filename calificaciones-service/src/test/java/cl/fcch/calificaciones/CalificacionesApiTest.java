package cl.fcch.calificaciones;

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

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testcalificaciones")
@AutoConfigureMockMvc
class CalificacionesApiTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    private String body(Object o) throws Exception { return json.writeValueAsString(o); }

    private long crearAlumno(String nombre, String propietario) throws Exception {
        String res = mvc.perform(post("/api/alumnos").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("nombre", nombre, "propietario", propietario))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return json.readTree(res).get("id").asLong();
    }

    @Test
    void crudAlumnoYNotas() throws Exception {
        long alumnoId = crearAlumno("Pedro Gomez", "crud@gmail.com");

        mvc.perform(get("/api/alumnos").param("propietario", "crud@gmail.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Pedro Gomez"));

        String res = mvc.perform(post("/api/calificaciones").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("alumnoId", alumnoId, "evaluacion", "Prueba 1", "nota", 5.5, "comentario", "Bien"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fecha").exists())
                .andReturn().getResponse().getContentAsString();
        long notaId = json.readTree(res).get("id").asLong();

        mvc.perform(put("/api/calificaciones/" + notaId).contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("evaluacion", "Prueba 1", "nota", 6.5, "comentario", "Mejoró"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nota").value(6.5));

        mvc.perform(get("/api/alumnos/" + alumnoId + "/calificaciones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        mvc.perform(get("/api/calificaciones").param("propietario", "crud@gmail.com"))
                .andExpect(jsonPath("$.length()").value(1));

        mvc.perform(delete("/api/calificaciones/" + notaId)).andExpect(status().isNoContent());
        mvc.perform(get("/api/calificaciones/" + notaId)).andExpect(status().isNotFound());
    }

    @Test
    void notaFueraDeRangoEsRechazada() throws Exception {
        long alumnoId = crearAlumno("Rango Test", "rango@gmail.com");
        mvc.perform(post("/api/calificaciones").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("alumnoId", alumnoId, "evaluacion", "P1", "nota", 7.5))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.nota").exists());
    }

    @Test
    void alumnoDuplicadoDevuelveConflicto() throws Exception {
        crearAlumno("Duplicado Uno", "dup@gmail.com");
        mvc.perform(post("/api/alumnos").contentType(MediaType.APPLICATION_JSON)
                        .content(body(Map.of("nombre", "duplicado uno", "propietario", "dup@gmail.com"))))
                .andExpect(status().isConflict());
    }

    @Test
    void eliminarAlumnoBorraSusNotas() throws Exception {
        long alumnoId = crearAlumno("Cascada Test", "casc@gmail.com");
        mvc.perform(post("/api/calificaciones").contentType(MediaType.APPLICATION_JSON)
                .content(body(Map.of("alumnoId", alumnoId, "evaluacion", "P1", "nota", 4.0))));
        mvc.perform(delete("/api/alumnos/" + alumnoId)).andExpect(status().isNoContent());
        mvc.perform(get("/api/calificaciones").param("propietario", "casc@gmail.com"))
                .andExpect(jsonPath("$.length()").value(0));
    }
}
