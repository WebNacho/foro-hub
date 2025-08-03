package com.aluracursos.forohub.infra.repository;

import com.aluracursos.forohub.domain.usuario.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {
}