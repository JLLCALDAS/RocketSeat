package br.com.jllcaldas.gestao_cursos.modules.cursos.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.jllcaldas.gestao_cursos.modules.cursos.entidades.EntidadeCurso;

public interface CursoRepository extends JpaRepository<EntidadeCurso, UUID> {
}
