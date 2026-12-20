package com.sonhodoce.springboot;

import com.sonhodoce.dto.CadastroClienteDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin
public class ClienteController {
    private final Fachada facade;
    public ClienteController(Fachada facade){
        this.facade = facade;
    }

    @PostMapping
    public ResponseEntity<String> cadastrar(@RequestBody CadastroClienteDTO dto){
        try{
            facade.cadastrarCliente(dto);
            return ResponseEntity.status(201).build();
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body("Erro ao cadastrar: " + e.getMessage());
        }
    }
}
