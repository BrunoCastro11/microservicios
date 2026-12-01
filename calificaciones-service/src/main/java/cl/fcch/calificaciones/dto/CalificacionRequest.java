package cl.fcch.calificaciones.dto;

import jakarta.validation.constraints.*;

public record CalificacionRequest(
        /** Obligatorio al crear; se ignora al actualizar. */
        Long alumnoId,

        @NotBlank(message = "Ingresa el nombre de la evaluación")
        @Size(max = 40, message = "Máximo 40 caracteres")
        String evaluacion,

        @NotNull(message = "Ingresa la nota")
        @DecimalMin(value = "1.0", message = "La nota debe estar entre 1,0 y 7,0")
        @DecimalMax(value = "7.0", message = "La nota debe estar entre 1,0 y 7,0")
        Double nota,

        @Size(max = 120, message = "Máximo 120 caracteres")
        String comentario) {
}
