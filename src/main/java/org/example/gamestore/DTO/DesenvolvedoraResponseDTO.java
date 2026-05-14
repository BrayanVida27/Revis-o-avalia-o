package org.example.gamestore.DTO;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DesenvolvedoraResponseDTO (
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long idDesenv,

        @NotBlank(message = "o nome do Desenvolvedor é obrigatorio")
        String nomeDesenvolvedor,

        String pais,

        @NotNull
        Integer anoFundacao
)
    {}
