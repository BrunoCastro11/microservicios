package cl.fcch.usuarios.dto;

import jakarta.validation.constraints.*;

public record RegistroRequest(
        @NotBlank(message = "Ingresa tu nombre")
        @Size(min = 3, max = 80, message = "Debe tener entre 3 y 80 letras")
        @Pattern(regexp = "^[\\p{L} ]*$", message = "Solo puede contener letras y espacios")
        String nombre,

        @NotBlank(message = "Ingresa tu correo")
        @Email(message = "El formato del correo no es válido")
        @Pattern(regexp = "(?i)^.+@gmail\\.com$", message = "Debes usar un correo Gmail (@gmail.com)")
        String correo,

        @NotBlank(message = "Ingresa tu contraseña")
        @Size(min = 6, max = 60, message = "Debe tener al menos 6 caracteres")
        @Pattern(regexp = "^\\S*$", message = "No puede contener espacios")
        String contrasena,

        @NotBlank(message = "Selecciona un rol")
        @Pattern(regexp = "DOCENTE|INSTRUCTOR", message = "El rol debe ser DOCENTE o INSTRUCTOR")
        String rol) {
}
