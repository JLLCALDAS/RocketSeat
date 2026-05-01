package br.com.jllcaldas.gestao_cursos.modules.cursos.usecases;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.jllcaldas.gestao_cursos.modules.cursos.repositories.CursoRepository;

@Service
public class DeletarCursoUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public void execute(UUID id) {
        if (!this.cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso não encontrado");
        }

        this.cursoRepository.deleteById(id);
    }
}
