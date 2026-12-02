package com.gescomin.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO con las credenciales enviadas para iniciar sesión en GESCOMIN.
 */
public record LoginRequest(
    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El formato del correo electrónico no es válido")
    String correo,

    @NotBlank(message = "La contraseña es obligatoria")
    String contrasena
) {}
