package org.example.gamestore.Controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.example.gamestore.DTO.JogoRequestDTO;
import org.example.gamestore.DTO.JogoResponseDTO;
import org.example.gamestore.service.JogoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jogos")
public class JogoController {

    private final JogoService service;


    public JogoController(JogoService service) {
        this.service = service;
    }

    public JogoResponseDTO salvar(@RequestBody @Valid JogoRequestDTO dto){
        return service.salvar(dto);
    }

    @Operation(summary = "mostra jogo", description = "Retorna jogo")
    @GetMapping("/{idJogo}")
    public JogoResponseDTO buscarId(@PathVariable Long idJogo){
        return service.buscarId(idJogo);
    }

}
