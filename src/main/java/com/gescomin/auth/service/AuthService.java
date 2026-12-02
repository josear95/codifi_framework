package com.gescomin.auth.service;

import com.gescomin.auth.config.JwtService;
import com.gescomin.auth.dto.AuthResponse;
import com.gescomin.auth.dto.LoginRequest;
import com.gescomin.auth.dto.RegisterRequest;
import com.gescomin.auth.model.Usuario;
import com.gescomin.auth.model.Usuario.RolUsuario;
import com.gescomin.auth.repository.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Servicio con la lógica de negocio para registro e inicio de sesión de usuarios.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    /**
     * Registra un nuevo usuario validando duplicados y cifrando su contraseña.
     */
    public AuthResponse registrar(RegisterRequest request) {
        String correoNormalizado = request.correo().trim().toLowerCase();

        if (usuarioRepository.existsByCorreoIgnoreCase(correoNormalizado)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con este correo.");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombreCompleto(request.nombreCompleto().trim());
        nuevoUsuario.setCorreo(correoNormalizado);
        nuevoUsuario.setContrasenaHash(passwordEncoder.encode(request.contrasena()));
        nuevoUsuario.setRol(RolUsuario.VENTAS);
        nuevoUsuario.setActivo(true);

        Usuario guardado = usuarioRepository.save(nuevoUsuario);
        String token = jwtService.generarToken(guardado);

        return AuthResponse.of(
                token,
                guardado.getId(),
                guardado.getNombreCompleto(),
                guardado.getCorreo(),
                guardado.getRol().name()
        );
    }

    /**
     * Autentica las credenciales del usuario y emite su token JWT.
     */
    public AuthResponse iniciarSesion(LoginRequest request) {
        String correoNormalizado = request.correo().trim().toLowerCase();

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(correoNormalizado, request.contrasena())
        );

        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(correoNormalizado)
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas."));

        if (Boolean.FALSE.equals(usuario.getActivo())) {
            throw new IllegalStateException("La cuenta se encuentra inactiva.");
        }

        String token = jwtService.generarToken(usuario);

        return AuthResponse.of(
                token,
                usuario.getId(),
                usuario.getNombreCompleto(),
                usuario.getCorreo(),
                usuario.getRol().name()
        );
    }
}
