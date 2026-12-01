package cl.fcch.calificaciones.service;

import cl.fcch.calificaciones.dto.CalificacionRequest;
import cl.fcch.calificaciones.model.Calificacion;
import cl.fcch.calificaciones.repository.AlumnoRepository;
import cl.fcch.calificaciones.repository.CalificacionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CalificacionService {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final CalificacionRepository notas;
    private final AlumnoRepository alumnos;

    public CalificacionService(CalificacionRepository notas, AlumnoRepository alumnos) {
        this.notas = notas;
        this.alumnos = alumnos;
    }

    public List<Calificacion> listarPorPropietario(String propietario) {
        return notas.listarPorPropietario(propietario.trim().toLowerCase());
    }

    public List<Calificacion> listarPorAlumno(Long alumnoId) {
        if (!alumnos.existsById(alumnoId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "alumnoId", "Alumno no encontrado");
        }
        return notas.findByAlumnoIdOrderByIdDesc(alumnoId);
    }

    public Calificacion obtener(Long id) {
        return notas.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "id", "Calificación no encontrada"));
    }

    public Calificacion crear(CalificacionRequest req) {
        if (req.alumnoId() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "alumnoId", "Falta el alumno");
        }
        if (!alumnos.existsById(req.alumnoId())) {
            throw new ApiException(HttpStatus.NOT_FOUND, "alumnoId", "Alumno no encontrado");
        }
        Calificacion c = new Calificacion(
                req.alumnoId(),
                req.evaluacion().trim(),
                req.nota(),
                req.comentario() == null ? "" : req.comentario().trim(),
                LocalDateTime.now().format(FORMATO));
        return notas.save(c);
    }

    public Calificacion actualizar(Long id, CalificacionRequest req) {
        Calificacion c = obtener(id);
        c.setEvaluacion(req.evaluacion().trim());
        c.setNota(req.nota());
        c.setComentario(req.comentario() == null ? "" : req.comentario().trim());
        return notas.save(c);
    }

    public void eliminar(Long id) {
        notas.delete(obtener(id));
    }
}
