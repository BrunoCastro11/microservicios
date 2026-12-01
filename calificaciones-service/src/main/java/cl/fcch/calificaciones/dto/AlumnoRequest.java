package cl.fcch.calificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlumnoRequest(
        @NotBlank(message = "Ingresa el nombre del alumno")
        @Size(min = 3, max = 60, message = "Debe tener entre 3 y 60 caracteres")
        String nombre,

        /** Obligatorio al crear; se ignora al actualizar. */
        String propietario) {
}
