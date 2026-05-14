package org.example.gamestore.DTO;
import org.example.gamestore.model.Jogo;

public record AvaliacaoResponseDTO (
        Long idAvaliacao,
        Integer nota,
        String comentario,
        Jogo jogo,
        String Avaliacao
)
    {}
