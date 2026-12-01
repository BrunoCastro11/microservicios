package cl.fcch.usuarios.service;

import cl.fcch.usuarios.model.Usuario;
import cl.fcch.usuarios.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatosDemo implements CommandLineRunner {

    private final UsuarioRepository repo;

    public DatosDemo(UsuarioRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            BCryptPasswordEncoder enc = new BCryptPasswordEncoder();
            repo.save(new Usuario("Docente Demo", "docente.demo@gmail.com", enc.encode("docente123"), "DOCENTE"));
            repo.save(new Usuario("Instructor Demo", "instructor.demo@gmail.com", enc.encode("instructor123"), "INSTRUCTOR"));
        }
    }
}
