package org.example.gamestore.DTO;

public record JogoResponseDTO(
    Long idJogo,
    String titulo,
    String genero,
    String descricao,
    Integer lancamento,
    Double preco,
    String classificacaoIndicativa,
    Long desenvolvedoraId,
    String avaliacao
) {}
