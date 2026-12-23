package com.sonhodoce.springboot;

import com.sonhodoce.dto.AtualizarStatusPedidoDTO;
import com.sonhodoce.dto.CadastroPedidoDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PUT,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
})
public class PedidoController {
    private final Fachada facade;

    public PedidoController(Fachada facade) {
        this.facade = facade;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody CadastroPedidoDTO dto) {
        try {
            int idPedido = facade.cadastrarPedido(dto);
            return ResponseEntity.status(201).body(Map.of("idPedido", idPedido));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao cadastrar pedido: " + e.getMessage());
        }
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<?> listarPorCliente(@PathVariable("clienteId") int clienteId) {
        try {
            return ResponseEntity.ok(facade.listarPedidosDoCliente(clienteId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao buscar pedidos: " + e.getMessage());
        }
    }

    @GetMapping("/pendentes")
    public ResponseEntity<?> listarPendentes() {
        try {
            return ResponseEntity.ok(facade.listarPedidosPendentes());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao buscar pedidos pendentes: " + e.getMessage());
        }
    }

    @GetMapping("/aprovados")
    public ResponseEntity<?> listarAprovados() {
        try {
            return ResponseEntity.ok(facade.listarPedidosAprovados());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao buscar pedidos aprovados: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<String> atualizarStatus(
            @PathVariable("id") int id,
            @RequestBody AtualizarStatusPedidoDTO dto
    ) {
        try {
            facade.atualizarStatusPedido(id, dto);
            return ResponseEntity.ok("Status atualizado com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao atualizar status: " + e.getMessage());
        }
    }
}
