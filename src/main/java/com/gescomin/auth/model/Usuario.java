package com.gescomin.auth.model;

import java.time.LocalDateTime;

/**
 * Modelo de dominio que representa un usuario de GESCOMIN almacenado en memoria.
 */
public class Usuario {

    private Long id;
    private String nombreCompleto;
    private String correo;
    private String contrasenaHash;
    private RolUsuario rol;
    private Boolean activo;
    private LocalDateTime fechaCreacion;

    public Usuario() {
        this.activo = true;
        this.fechaCreacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setRol(RolUsuario rol) {
        this.rol = rol;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * Roles operativos disponibles dentro del sistema GESCOMIN.
     */
    public enum RolUsuario {
        ADMIN,
        COMPRAS,
        INVENTARIO,
        VENTAS
    }
}
