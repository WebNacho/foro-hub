package com.aluracursos.forohub.domain.topico;

import com.aluracursos.forohub.domain.curso.Curso;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.infra.repository.CursoRepository;
import com.aluracursos.forohub.infra.repository.TopicoRepository;
import com.aluracursos.forohub.infra.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public TopicoResponseDTO registrarTopico(TopicoDTO topicoDTO) {
        Usuario usuario = usuarioRepository.findById(topicoDTO.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(topicoDTO.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Topico topico = new Topico(topicoDTO.titulo(), topicoDTO.mensaje(), curso);
        topico.setUsuario(usuario);

        Topico topicoGuardado = topicoRepository.save(topico);

        return new TopicoResponseDTO(
                topicoGuardado.getId(),
                topicoGuardado.getTitulo(),
                topicoGuardado.getMensaje(),
                topicoGuardado.getFechaCreacion(),
                topicoGuardado.getEstado(),
                topicoGuardado.getUsuario().getNombre(),
                topicoGuardado.getCurso().getCurso());
    }

    public List<TopicoResponseDTO> listarTodosLosTopicos() {
        return topicoRepository.findAll().stream()
                .map(this::convertirATopicoResponseDTO)
                .collect(Collectors.toList());
    }

    public TopicoResponseDTO detallarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        return convertirATopicoResponseDTO(topico);
    }

    public TopicoResponseDTO actualizarTopico(Long id, TopicoDTO topicoDTO) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        Usuario usuario = usuarioRepository.findById(topicoDTO.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(topicoDTO.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        topico.setTitulo(topicoDTO.titulo());
        topico.setMensaje(topicoDTO.mensaje());
        topico.setUsuario(usuario);
        topico.setCurso(curso);

        Topico topicoActualizado = topicoRepository.save(topico);

        return convertirATopicoResponseDTO(topicoActualizado);
    }

    public void eliminarTopico(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new RuntimeException("Tópico no encontrado");
        }
        topicoRepository.deleteById(id);
    }

    private TopicoResponseDTO convertirATopicoResponseDTO(Topico topico) {
        return new TopicoResponseDTO(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getEstado(),
                topico.getUsuario().getNombre(),
                topico.getCurso().getCurso());
    }
}