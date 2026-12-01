package cl.fcch.usuarios.dto;

import jakarta.validation.constraints.*;

public record ActualizarRequest(
        @NotBlank(message = "Ingresa tu nombre")
        @Size(min = 3, max = 80, message = "Debe tener entre 3 y 80 letras")
        @Pattern(regexp = "^[\\p{L} ]*$", message = "Solo puede contener letras y espacios")
        String nombre,

        @Pattern(regexp = "^(\\S{6,60})?$", message = "Debe tener al menos 6 caracteres y no contener espacios")
        String contrasena) {
}
