package com.aluracursos.forohub.infra.repository;

import com.aluracursos.forohub.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Optional<Topico> findByTitulo(String titulo);
    List<Topico> findTop10ByOrderByFechaCreacionAsc();
}