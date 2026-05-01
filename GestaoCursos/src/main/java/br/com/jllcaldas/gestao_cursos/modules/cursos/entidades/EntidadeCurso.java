package br.com.jllcaldas.gestao_cursos.modules.cursos.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

@Data
@Entity(name = "curso")
public class EntidadeCurso {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private String categoria;
    private Boolean ativo;
    
    @CreationTimestamp
    private LocalDateTime criadoEm;
    
    @CreationTimestamp
    private LocalDateTime atualizadoEm;
}
