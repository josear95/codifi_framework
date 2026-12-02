package com.gescomin.auth.repository;

import com.gescomin.auth.model.Usuario;
import com.gescomin.auth.model.Usuario.RolUsuario;
import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

/**
 * Repositorio en memoria que simula la persistencia de usuarios sin base de datos.
 */
@Repository
public class UsuarioRepository {

    private final Map<String, Usuario> usuariosPorCorreo = new ConcurrentHashMap<>();
    private final AtomicLong secuenciaId = new AtomicLong(1);
    private final PasswordEncoder passwordEncoder;

    public UsuarioRepository(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Precarga un usuario administrador de prueba al arrancar la aplicación.
     */
    @PostConstruct
    public void cargarUsuarioDemo() {
        Usuario admin = new Usuario();
        admin.setNombreCompleto("Administrador GESCOMIN");
        admin.setCorreo("admin@gescomin.com");
        admin.setContrasenaHash(passwordEncoder.encode("Admin1234"));
        admin.setRol(RolUsuario.ADMIN);
        save(admin);
    }

    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(secuenciaId.getAndIncrement());
        }
        String clave = usuario.getCorreo().trim().toLowerCase();
        usuariosPorCorreo.put(clave, usuario);
        return usuario;
    }

    public Optional<Usuario> findByCorreoIgnoreCase(String correo) {
        if (correo == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(usuariosPorCorreo.get(correo.trim().toLowerCase()));
    }

    public boolean existsByCorreoIgnoreCase(String correo) {
        if (correo == null) {
            return false;
        }
        return usuariosPorCorreo.containsKey(correo.trim().toLowerCase());
    }
}
