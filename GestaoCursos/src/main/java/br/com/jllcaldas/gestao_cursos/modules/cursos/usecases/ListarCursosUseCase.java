package br.com.jllcaldas.gestao_cursos.modules.cursos.usecases;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.jllcaldas.gestao_cursos.modules.cursos.entidades.EntidadeCurso;
import br.com.jllcaldas.gestao_cursos.modules.cursos.repositories.CursoRepository;

@Service
public class ListarCursosUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public List<EntidadeCurso> execute() {
        return this.cursoRepository.findAll();
    }
}
