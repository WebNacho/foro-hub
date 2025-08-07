package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.perfil.Perfil;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.infra.repository.PerfilRepository;
import com.aluracursos.forohub.infra.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody @Valid DatosRegistroUsuario datos) {
        // Buscar el perfil por defecto (USER)
        var perfil = perfilRepository.findByPerfil("USER")
                .orElseGet(() -> {
                    var nuevoPerfil = new Perfil("USER");
                    return perfilRepository.save(nuevoPerfil);
                });

        // Crear usuario con contraseña encriptada
        var usuario = new Usuario(
                datos.nombre(),
                datos.email(),
                passwordEncoder.encode(datos.password()));
        usuario.setPerfil(perfil);

        var usuarioGuardado = usuarioRepository.save(usuario);
        return ResponseEntity.ok(usuarioGuardado);
    }

    public record DatosRegistroUsuario(
            String nombre,
            String email,
            String password) {
    }
}