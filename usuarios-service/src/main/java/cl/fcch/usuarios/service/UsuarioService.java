package cl.fcch.usuarios.service;

import cl.fcch.usuarios.dto.*;
import cl.fcch.usuarios.model.Usuario;
import cl.fcch.usuarios.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public UsuarioResponse registrar(RegistroRequest req) {
        String correo = normalizar(req.correo());
        if (repo.existsByCorreo(correo)) {
            throw new ApiException(HttpStatus.CONFLICT, "correo", "Ya existe una cuenta con este correo");
        }
        Usuario u = new Usuario(req.nombre().trim(), correo, encoder.encode(req.contrasena()), req.rol());
        return UsuarioResponse.de(repo.save(u));
    }

    public UsuarioResponse login(LoginRequest req) {
        Usuario u = repo.findByCorreo(normalizar(req.correo()))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "correo", "No existe una cuenta con este correo"));
        if (!encoder.matches(req.contrasena(), u.getContrasena())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "contrasena", "Contraseña incorrecta");
        }
        return UsuarioResponse.de(u);
    }

    public List<UsuarioResponse> listar() {
        return repo.findAll().stream().map(UsuarioResponse::de).toList();
    }

    public UsuarioResponse obtener(Long id) {
        return UsuarioResponse.de(buscar(id));
    }

    public UsuarioResponse actualizar(Long id, ActualizarRequest req) {
        Usuario u = buscar(id);
        u.setNombre(req.nombre().trim());
        if (req.contrasena() != null && !req.contrasena().isEmpty()) {
            u.setContrasena(encoder.encode(req.contrasena()));
        }
        return UsuarioResponse.de(repo.save(u));
    }

    public void eliminar(Long id) {
        repo.delete(buscar(id));
    }

    private Usuario buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "id", "Usuario no encontrado"));
    }

    private String normalizar(String correo) {
        return correo.trim().toLowerCase();
    }
}
