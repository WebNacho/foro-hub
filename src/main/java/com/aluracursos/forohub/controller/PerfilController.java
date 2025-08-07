package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.perfil.DatosRegistroPerfil;
import com.aluracursos.forohub.domain.perfil.Perfil;
import com.aluracursos.forohub.infra.repository.PerfilRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/perfiles")
@SecurityRequirement(name = "bearer-key")
public class PerfilController {

    @Autowired
   private PerfilRepository perfilRepository;

    @PostMapping
    public ResponseEntity<Perfil> registrarPerfil(@RequestBody @Valid DatosRegistroPerfil datos) {
        var perfil = new Perfil(datos.perfil());
        var perfilGuardado = perfilRepository.save(perfil);
        return ResponseEntity.ok(perfilGuardado);
    }
}