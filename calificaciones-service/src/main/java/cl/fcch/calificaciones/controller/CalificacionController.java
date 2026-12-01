package cl.fcch.calificaciones.controller;

import cl.fcch.calificaciones.dto.CalificacionRequest;
import cl.fcch.calificaciones.model.Calificacion;
import cl.fcch.calificaciones.service.CalificacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
public class CalificacionController {

    private final CalificacionService service;

    public CalificacionController(CalificacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Calificacion> listar(@RequestParam String propietario) {
        return service.listarPorPropietario(propietario);
    }

    @GetMapping("/{id}")
    public Calificacion obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Calificacion crear(@Valid @RequestBody CalificacionRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Calificacion actualizar(@PathVariable Long id, @Valid @RequestBody CalificacionRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
