package com.gescomin.auth.dto;

/**
 * DTO de respuesta devuelto tras un registro o inicio de sesión exitoso.
 */
public record AuthResponse(
    String token,
    String tipoToken,
    Long usuarioId,
    String nombreCompleto,
    String correo,
    String rol
) {
    public static AuthResponse of(
            String token,
            Long usuarioId,
            String nombreCompleto,
            String correo,
            String rol
    ) {
        return new AuthResponse(token, "Bearer", usuarioId, nombreCompleto, correo, rol);
    }
}
