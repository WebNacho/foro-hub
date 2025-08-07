package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.topico.TopicoDTO;
import com.aluracursos.forohub.domain.topico.TopicoResponseDTO;
import com.aluracursos.forohub.domain.topico.TopicoService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<TopicoResponseDTO> registrarTopico(@RequestBody @Valid TopicoDTO topicoDTO) {
        TopicoResponseDTO topicoRegistrado = topicoService.registrarTopico(topicoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(topicoRegistrado);
    }

    @GetMapping
    public ResponseEntity<List<TopicoResponseDTO>> listarTodosLosTopicos() {
        List<TopicoResponseDTO> topicos = topicoService.listarTodosLosTopicos();
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/recientes")
    public ResponseEntity<List<TopicoResponseDTO>> listarTopicosRecientes() {
        List<TopicoResponseDTO> topicos = topicoService.listarTop10PorFechaCreacion();
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> detallarTopico(@PathVariable Long id) {
        TopicoResponseDTO topico = topicoService.detallarTopico(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> actualizarTopico(@PathVariable Long id,
            @RequestBody @Valid TopicoDTO topicoDTO) {
        TopicoResponseDTO topicoActualizado = topicoService.actualizarTopico(id, topicoDTO);
        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}