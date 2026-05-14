package org.example.gamestore.DTO;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JogoRequestDTO(

    @NotBlank(message = "O titulo precisa ser preenchido")
    String titulo,

    @NotBlank(message = "O genero não pode ser nulo")
    String genero,

    String descricao,

    @NotNull(message = "O jogo precisa ter uma data de lançamento")
    Integer lancamento,

    @NotNull(message = "O jogo precisa ter preço")
    Double preco,

    @NotNull(message = "Precisa ter Classificação Indicativa ")
    String classificacaoIndicativa,

    @ManyToOne
    @JoinColumn(name = "desenvolvedoraId")
    Long desenvolvedoraId,

    String avaliacao
 )   {}
