package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.curso.Curso;
import com.aluracursos.forohub.domain.curso.DatosRegistroCurso;
import com.aluracursos.forohub.infra.repository.CursoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cursos")
@SecurityRequirement(name = "bearer-key")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    public ResponseEntity<Curso> registrarCurso(@RequestBody @Valid DatosRegistroCurso datos) {
        var curso = new Curso(datos.curso());
        var cursoGuardado = cursoRepository.save(curso);
        return ResponseEntity.ok(cursoGuardado);
    }
}