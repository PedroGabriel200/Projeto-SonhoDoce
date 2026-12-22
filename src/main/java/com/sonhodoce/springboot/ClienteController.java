package com.sonhodoce.springboot;

import com.sonhodoce.dto.AtualizarClienteDTO;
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
    public ResponseEntity<?> buscarPorId(@PathVariable("id") int id) {
        try {
            return ResponseEntity.ok(facade.buscarClientePorId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(
            @PathVariable("id") int id,
            @RequestBody AtualizarClienteDTO dto
    ) {
        try {
            facade.atualizarCliente(id, dto);
            return ResponseEntity.ok("Dados atualizados com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao atualizar dados: " + e.getMessage());
        }
    }
}
