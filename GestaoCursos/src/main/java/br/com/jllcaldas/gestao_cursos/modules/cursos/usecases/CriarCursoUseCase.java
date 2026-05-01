package br.com.jllcaldas.gestao_cursos.modules.cursos.usecases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.jllcaldas.gestao_cursos.modules.cursos.dto.CursoRequestDTO;
import br.com.jllcaldas.gestao_cursos.modules.cursos.entidades.EntidadeCurso;
import br.com.jllcaldas.gestao_cursos.modules.cursos.repositories.CursoRepository;

@Service
public class CriarCursoUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public EntidadeCurso execute(CursoRequestDTO dto) {
        EntidadeCurso curso = new EntidadeCurso();
        curso.setNome(dto.getNome());
        curso.setCategoria(dto.getCategoria());
        curso.setAtivo(true);

        return this.cursoRepository.save(curso);
    }
}
