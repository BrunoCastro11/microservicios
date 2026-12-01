package cl.fcch.calificaciones.repository;

import cl.fcch.calificaciones.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    List<Alumno> findByPropietarioOrderByNombreAsc(String propietario);
    boolean existsByPropietarioAndNombreIgnoreCase(String propietario, String nombre);
}
