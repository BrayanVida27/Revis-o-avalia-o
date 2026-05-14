package org.example.gamestore.service;

import org.example.gamestore.DTO.JogoRequestDTO;
import org.example.gamestore.DTO.JogoResponseDTO;
import org.example.gamestore.exception.RecursoNaoEncontradoException;
import org.example.gamestore.model.Jogo;
import org.example.gamestore.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class JogoService {
    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public JogoResponseDTO salvar(JogoRequestDTO dto){
        Jogo jogo = toEntity(dto);
        Jogo salvo = repository.save(jogo);
        return toResponseDTO(salvo);
    }

    public JogoResponseDTO buscarId(Long idJogo){
        Jogo jogo = repository.findById(idJogo).orElseThrow(() ->
        new RecursoNaoEncontradoException("Jogo não foi encontrado"));
        return toResponseDTO(jogo);
    }

    public List<JogoResponseDTO>  lista(){
        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private Jogo toEntity(JogoRequestDTO dto){
        Jogo jogo = new Jogo();
        jogo.setTitulo(dto.titulo());
        jogo.setGenero(dto.genero());
        jogo.setDescricao(dto.descricao());
        jogo.setLancamento(dto.lancamento());
        jogo.setPreco(dto.preco());
        jogo.setClassificacaoIndicativa(dto.classificacaoIndicativa());
        jogo.setDesenvolvedoraId(dto.desenvolvedoraId());
        return jogo;
    }

    private JogoResponseDTO toResponseDTO(Jogo jogo){
        return new JogoResponseDTO(
                jogo.getIdJogo(),
                jogo.getTitulo(),
                jogo.getGenero(),
                jogo.getDescricao(),
                jogo.getLancamento(),
                jogo.getPreco(),
                jogo.getClassificacaoIndicativa(),
                jogo.getDesenvolvedoraId(),
                jogo.getAvaliacao().toString()

        );
    }
}
