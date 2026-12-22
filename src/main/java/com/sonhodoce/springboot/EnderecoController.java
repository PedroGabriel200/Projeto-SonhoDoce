package com.sonhodoce.springboot;

import com.sonhodoce.dto.EnderecoDTO;
import com.sonhodoce.facade.Fachada;
import com.sonhodoce.model.Endereco;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes/{id}/enderecos")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PUT,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
})
public class EnderecoController {

    private final Fachada facade;

    public EnderecoController(Fachada facade) {
        this.facade = facade;
    }

    @GetMapping
    public List<Endereco> listar(@PathVariable("id") int id) {
        return facade.listarEnderecos(id);
    }

    @PutMapping("/{enderecoId}")
    public ResponseEntity<String> atualizar(
            @PathVariable("id") int id,
            @PathVariable("enderecoId") int enderecoId,
            @RequestBody EnderecoDTO dto
    ) {
        try {
            facade.atualizarEndereco(id, enderecoId, dto);
            return ResponseEntity.ok("Endereço atualizado com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao atualizar endereço: " + e.getMessage());
        }
    }
}