package br.com.jllcaldas.gestao_cursos.modules.cursos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CursoUpdateRequestDTO {

    @NotBlank(message = "O campo [nome] é obrigatório")
    private String nome;

    @NotBlank(message = "O campo [categoria] é obrigatório")
    private String categoria;
}
