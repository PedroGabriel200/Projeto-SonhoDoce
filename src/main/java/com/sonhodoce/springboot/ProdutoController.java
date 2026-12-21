package com.sonhodoce.springboot;

import com.sonhodoce.facade.Fachada;
import com.sonhodoce.model.Produto;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}