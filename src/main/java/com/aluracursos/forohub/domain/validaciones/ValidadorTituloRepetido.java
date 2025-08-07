package com.aluracursos.forohub.domain.validaciones;

import com.aluracursos.forohub.domain.topico.TopicoDTO;
import com.aluracursos.forohub.domain.topico.TopicoResponseDTO;
import com.aluracursos.forohub.infra.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorTituloRepetido {

    @Autowired
    private TopicoRepository topicoRepository;

    public TopicoResponseDTO validar(TopicoDTO topicoDTO) {
        var topicoExistente = topicoRepository.findByTitulo(topicoDTO.titulo());
        if (topicoExistente.isPresent()) {
            throw new RuntimeException("Ya existe un tópico con el título: " + topicoDTO.titulo());
        }
        return null;
    }
}
