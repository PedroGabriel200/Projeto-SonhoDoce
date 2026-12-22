package com.sonhodoce.springboot;

import com.sonhodoce.dto.CadastroPagamentoDTO;
import com.sonhodoce.facade.Fachada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagamentos")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PUT,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
})
public class PagamentoController {

    private final Fachada facade;

    public PagamentoController(Fachada facade) {
        this.facade = facade;
    }

    @PostMapping
    public ResponseEntity<String> registrar(@RequestBody CadastroPagamentoDTO dto) {
        try {
            facade.registrarPagamentoPago(dto);
            return ResponseEntity.status(201).body("Pagamento registrado como PAGO.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro ao registrar pagamento: " + e.getMessage());
        }
    }
}