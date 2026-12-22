package com.sonhodoce.springboot;

import com.sonhodoce.dto.ProdutoDTO;
import com.sonhodoce.facade.Fachada;
import com.sonhodoce.model.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin
public class ProdutoController {

    private final Fachada facade;

    public ProdutoController(Fachada facade) {
        this.facade = facade;
    }

    // GET /api/produtos -> só os produtos ativos, que aparecem no cardápio
    @GetMapping
    public List<Produto> listar() {
        return facade.listarProdutosAtivos();
    }

    @GetMapping("/todos")
    public List<Produto> listarTodos() {
        return facade.listarProdutos();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody ProdutoDTO dto) {
        try {
            Produto produto = facade.cadastrarProduto(dto);
            return ResponseEntity.status(201).body(produto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao cadastrar produto: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable("id") long id, @RequestBody ProdutoDTO dto) {
        try {
            Produto produto = facade.atualizarProduto(id, dto);
            return ResponseEntity.ok(produto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao atualizar produto: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") long id) {
        try {
            boolean apagado = facade.removerProduto(id);
            if (apagado) {
                return ResponseEntity.ok("Produto apagado com sucesso.");
            }
            return ResponseEntity.ok("Produto já está em pedidos, então foi desativado.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao deletar produto: " + e.getMessage());
        }
    }
}
