package com.aluracursos.forohub.domain.validaciones;

import com.aluracursos.forohub.domain.topico.TopicoResponseDTO;
import com.aluracursos.forohub.domain.topico.TopicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MostrarLos10PrimerosOrdenPorFecha {

    @Autowired
    private TopicoService topicoService;

    public List<TopicoResponseDTO> obtenerTopicos() {
        return topicoService.listarTop10PorFechaCreacion();
    }
}
