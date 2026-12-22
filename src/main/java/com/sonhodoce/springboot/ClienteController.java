package com.sonhodoce.springboot;

import com.sonhodoce.dto.CadastroClienteDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PUT,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
})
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
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        try {
            return ResponseEntity.ok(facade.buscarClientePorId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
