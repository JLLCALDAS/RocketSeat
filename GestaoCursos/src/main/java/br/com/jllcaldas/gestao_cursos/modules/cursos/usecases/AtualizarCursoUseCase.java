package br.com.jllcaldas.gestao_cursos.modules.cursos.usecases;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.jllcaldas.gestao_cursos.modules.cursos.dto.CursoUpdateRequestDTO;
import br.com.jllcaldas.gestao_cursos.modules.cursos.entidades.EntidadeCurso;
import br.com.jllcaldas.gestao_cursos.modules.cursos.repositories.CursoRepository;

@Service
public class AtualizarCursoUseCase {

    @Autowired
    private CursoRepository cursoRepository;
    
    public EntidadeCurso execute(UUID id, CursoUpdateRequestDTO dto) {
        EntidadeCurso curso = this.cursoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        curso.setNome(dto.getNome());
        curso.setCategoria(dto.getCategoria());

        return this.cursoRepository.save(curso);
    }
}
