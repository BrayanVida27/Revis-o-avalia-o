package org.example.gamestore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idJogo;

    @NotBlank(message = "O titulo precisa ser preenchido")
    private String titulo;

    private String descricao;

    @NotBlank(message = "O genero não pode ser nulo")
    private String genero;

    @NotNull(message = "O jogo precisa ter uma data de lançamento")
    private Integer lancamento;

    @NotNull(message = "O jogo precisa ter preço")
    private Double preco;

    @NotNull(message = "Precisa ter Classificação Indicativa ")
    private String classificacaoIndicativa;

    @ManyToOne
    @JoinColumn(name = "desenvolvedoraId")
    private Long desenvolvedoraId;

    @OneToMany(mappedBy = "Jogo")
    private List<Avaliacao> avaliacao = new ArrayList<>();

    public Jogo(){}

}
