package com.sonhodoce.springboot;

import com.sonhodoce.dto.CadastroFuncionarioDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
})
public class FuncionarioController {
    private final Fachada facade;
    public FuncionarioController(Fachada facade){
        this.facade = facade;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        try {
            return ResponseEntity.ok(facade.listarFuncionarios());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao listar funcionários: " + e.getMessage());
        }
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

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") int id) {
        try {
            boolean apagado = facade.removerFuncionario(id);
            if (apagado) {
                return ResponseEntity.ok("Funcionário deletado com sucesso.");
            }
            return ResponseEntity.ok("Funcionário já possui pedidos vinculados, então foi desativado.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao deletar funcionário: " + e.getMessage());
        }
    }
}
