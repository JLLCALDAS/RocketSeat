package br.com.jllcaldas.gestao_cursos.modules.cursos.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.jllcaldas.gestao_cursos.modules.cursos.dto.CursoRequestDTO;
import br.com.jllcaldas.gestao_cursos.modules.cursos.dto.CursoUpdateRequestDTO;
import br.com.jllcaldas.gestao_cursos.modules.cursos.entidades.EntidadeCurso;
import br.com.jllcaldas.gestao_cursos.modules.cursos.usecases.AlternarAtivoCursoUseCase;
import br.com.jllcaldas.gestao_cursos.modules.cursos.usecases.AtualizarCursoUseCase;
import br.com.jllcaldas.gestao_cursos.modules.cursos.usecases.CriarCursoUseCase;
import br.com.jllcaldas.gestao_cursos.modules.cursos.usecases.DeletarCursoUseCase;
import br.com.jllcaldas.gestao_cursos.modules.cursos.usecases.ListarCursosUseCase;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CriarCursoUseCase criarCursoUseCase;

    @Autowired
    private ListarCursosUseCase listarCursosUseCase;

    @Autowired
    private AtualizarCursoUseCase atualizarCursoUseCase;

    @Autowired
    private DeletarCursoUseCase deletarCursoUseCase;

    @Autowired
    private AlternarAtivoCursoUseCase alternarAtivoCursoUseCase;

    @PostMapping("/")
    public EntidadeCurso criar(@Valid @RequestBody CursoRequestDTO dto) {
        return this.criarCursoUseCase.execute(dto);
    }

    @GetMapping("/")
    public List<EntidadeCurso> listar() {
        return this.listarCursosUseCase.execute();
    }

    @PutMapping("/{id}")
    public EntidadeCurso atualizar(@PathVariable UUID id, @Valid @RequestBody CursoUpdateRequestDTO dto) {
        return this.atualizarCursoUseCase.execute(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        this.deletarCursoUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/ativo")
    public EntidadeCurso alternarAtivo(@PathVariable UUID id) {
        return this.alternarAtivoCursoUseCase.execute(id);
    }
}
