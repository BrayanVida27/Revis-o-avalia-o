package org.example.gamestore.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Desenvolvedora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDesenv;

    @NotBlank(message = "o nome do Desenvolvedor é obrigatorio")
    private String nomeDesenvolvedor;

    private String pais;

    @NotNull
    private Integer anoFundacao;
}
