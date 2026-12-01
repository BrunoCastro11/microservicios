package cl.fcch.calificaciones.repository;

import cl.fcch.calificaciones.model.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {

    List<Calificacion> findByAlumnoIdOrderByIdDesc(Long alumnoId);

    void deleteByAlumnoId(Long alumnoId);

    @Query("select c from Calificacion c where c.alumnoId in " +
            "(select a.id from Alumno a where a.propietario = :propietario) order by c.id desc")
    List<Calificacion> listarPorPropietario(@Param("propietario") String propietario);
}
