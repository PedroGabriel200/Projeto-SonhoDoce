package com.sonhodoce.springboot;

import com.sonhodoce.dto.EnderecoDTO;
import com.sonhodoce.dto.TelefoneDTO;
import com.sonhodoce.facade.Fachada;
import com.sonhodoce.model.Telefone;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes/{id}/telefones")
@CrossOrigin
public class TelefoneController {

    private final Fachada facade;

    public TelefoneController(Fachada facade) {
        this.facade = facade;
    }

    @PostMapping
    public ResponseEntity<String> cadastrar(@PathVariable("id") int id, @RequestBody TelefoneDTO dto) {
        try {
            facade.cadastrarTelefone(id, dto);
            return ResponseEntity.status(201).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao cadastrar telefone: " + e.getMessage());
        }
    }

    @GetMapping
    public List<Telefone> listar(@PathVariable("id") int id) {
        return facade.listarTelefones(id);
    }

    @PutMapping("/{telefoneId}")
    public ResponseEntity<String> atualizar(
            @PathVariable("id") int id,
            @PathVariable("telefoneId") int telefoneId,
            @RequestBody TelefoneDTO dto
    ) {
        try {
            facade.atualizarTelefone(id, telefoneId, dto);
            return ResponseEntity.ok("Telefone atualizado com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao atualizar telefone: " + e.getMessage());
        }
    }
}
