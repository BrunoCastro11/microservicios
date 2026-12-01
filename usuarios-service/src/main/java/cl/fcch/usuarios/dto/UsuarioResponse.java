package cl.fcch.usuarios.dto;

import cl.fcch.usuarios.model.Usuario;

public record UsuarioResponse(Long id, String nombre, String correo, String rol) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getCorreo(), u.getRol());
    }
}
