package com.aluracursos.forohub.domain.topico;

import java.time.LocalDateTime;

public record TopicoResponseDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        TopicoEstado estado,
        String nombreUsuario,
        String nombreCurso) {
}