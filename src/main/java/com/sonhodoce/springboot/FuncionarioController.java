package com.sonhodoce.springboot;

import com.sonhodoce.dto.CadastroClienteDTO;
import com.sonhodoce.dto.CadastroFuncionarioDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin
public class FuncionarioController {
    private final Fachada facade;
    public FuncionarioController(Fachada facade){
        this.facade = facade;
    }

    @PostMapping
    public ResponseEntity<String> cadastrar(@RequestBody CadastroFuncionarioDTO dto){
        try{
            facade.cadastrarFuncionario(dto);
            return ResponseEntity.status(201).build();
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body("Erro ao cadastrar: " + e.getMessage());
        }
    }
}
