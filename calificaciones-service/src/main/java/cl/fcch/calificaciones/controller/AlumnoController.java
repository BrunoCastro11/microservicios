package cl.fcch.calificaciones.controller;

import cl.fcch.calificaciones.dto.AlumnoRequest;
import cl.fcch.calificaciones.model.Alumno;
import cl.fcch.calificaciones.model.Calificacion;
import cl.fcch.calificaciones.service.AlumnoService;
import cl.fcch.calificaciones.service.CalificacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    private final AlumnoService service;
    private final CalificacionService calificaciones;

    public AlumnoController(AlumnoService service, CalificacionService calificaciones) {
        this.service = service;
        this.calificaciones = calificaciones;
    }

    @GetMapping
    public List<Alumno> listar(@RequestParam String propietario) {
        return service.listar(propietario);
    }

    @GetMapping("/{id}")
    public Alumno obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @GetMapping("/{id}/calificaciones")
    public List<Calificacion> calificacionesDeAlumno(@PathVariable Long id) {
        return calificaciones.listarPorAlumno(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Alumno crear(@Valid @RequestBody AlumnoRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Long id, @Valid @RequestBody AlumnoRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
