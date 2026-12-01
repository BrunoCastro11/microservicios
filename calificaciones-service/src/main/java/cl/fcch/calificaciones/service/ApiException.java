package cl.fcch.calificaciones.service;

import org.springframework.http.HttpStatus;

import java.util.Map;

/** Error de negocio con código HTTP y mensajes por campo. */
public class ApiException extends RuntimeException {
    private final HttpStatus status;
    private final Map<String, String> errores;

    public ApiException(HttpStatus status, String campo, String mensaje) {
        super(mensaje);
        this.status = status;
        this.errores = Map.of(campo, mensaje);
    }

    public HttpStatus getStatus() { return status; }
    public Map<String, String> getErrores() { return errores; }
}
