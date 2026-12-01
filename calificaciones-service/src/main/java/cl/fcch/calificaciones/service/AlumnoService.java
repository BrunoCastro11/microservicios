package cl.fcch.calificaciones.service;

import cl.fcch.calificaciones.dto.AlumnoRequest;
import cl.fcch.calificaciones.model.Alumno;
import cl.fcch.calificaciones.repository.AlumnoRepository;
import cl.fcch.calificaciones.repository.CalificacionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AlumnoService {

    private final AlumnoRepository alumnos;
    private final CalificacionRepository notas;

    public AlumnoService(AlumnoRepository alumnos, CalificacionRepository notas) {
        this.alumnos = alumnos;
        this.notas = notas;
    }

    public List<Alumno> listar(String propietario) {
        return alumnos.findByPropietarioOrderByNombreAsc(propietario.trim().toLowerCase());
    }

    public Alumno obtener(Long id) {
        return alumnos.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "id", "Alumno no encontrado"));
    }

    public Alumno crear(AlumnoRequest req) {
        if (req.propietario() == null || req.propietario().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "propietario", "Falta el propietario");
        }
        String propietario = req.propietario().trim().toLowerCase();
        String nombre = req.nombre().trim();
        if (alumnos.existsByPropietarioAndNombreIgnoreCase(propietario, nombre)) {
            throw new ApiException(HttpStatus.CONFLICT, "nombre", "Ya registraste un alumno con ese nombre");
        }
        return alumnos.save(new Alumno(nombre, propietario));
    }

    public Alumno actualizar(Long id, AlumnoRequest req) {
        Alumno a = obtener(id);
        String nombre = req.nombre().trim();
        if (!a.getNombre().equalsIgnoreCase(nombre)
                && alumnos.existsByPropietarioAndNombreIgnoreCase(a.getPropietario(), nombre)) {
            throw new ApiException(HttpStatus.CONFLICT, "nombre", "Ya registraste un alumno con ese nombre");
        }
        a.setNombre(nombre);
        return alumnos.save(a);
    }

    /** Elimina también las notas del alumno (equivale al CASCADE de Room). */
    @Transactional
    public void eliminar(Long id) {
        Alumno a = obtener(id);
        notas.deleteByAlumnoId(id);
        alumnos.delete(a);
    }
}
