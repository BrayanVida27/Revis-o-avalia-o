package org.example.gamestore.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAvaliacao;

    @NotNull
    @Min(value = 0)
    @Max(value = 10)
    private Integer nota;

    @NotBlank
    private String comentario;

    @ManyToOne
    @JoinColumn(name = "idJogo")
    private Jogo jogo;

    public Avaliacao(){}
}
