package com.aluracursos.forohub.domain.respuesta;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RespuestaDTO  {
    private Long id;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    private String nombreAutor;

    public RespuestaDTO(Respuesta respuesta) {
        this.id = respuesta.getId();
        this.mensaje = respuesta.getMensaje();
        this.fechaCreacion = respuesta.getFechaCreacion();
        this.nombreAutor = respuesta.getAutor().getNombre();
    }
}
