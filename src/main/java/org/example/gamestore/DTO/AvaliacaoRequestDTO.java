package org.example.gamestore.DTO;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.gamestore.model.Jogo;

public record AvaliacaoRequestDTO(
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long idAvaliacao,

        @NotNull
        @Min(value = 0)
        @Max(value = 10)
        Integer nota,

        @NotBlank
        String comentario,

        @ManyToOne
        @JoinColumn(name = "idJogo")
        Jogo jogo,

        String Avaliacao
)
    {}
