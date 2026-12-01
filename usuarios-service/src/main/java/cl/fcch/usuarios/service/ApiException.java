package cl.fcch.usuarios.service;

import org.springframework.http.HttpStatus;

import java.util.Map;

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
