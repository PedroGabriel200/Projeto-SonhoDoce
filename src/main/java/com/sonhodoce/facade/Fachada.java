package com.sonhodoce.facade;

import com.sonhodoce.model.Pagamento;
import com.sonhodoce.service.PagamentoService;
import com.sonhodoce.service.PedidoService;
import com.sonhodoce.service.ProdutoService;
import com.sonhodoce.service.UsuarioService;

import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class Fachada {

    private final PedidoService pedidoService;
    private final PagamentoService pagamentoService;
    private final UsuarioService usuarioService;
    private final ProdutoService produtoService;

    public Fachada(PedidoService pedidoService,
            PagamentoService pagamentoService,
            UsuarioService usuarioService,
            ProdutoService produtoService) {
        this.pedidoService = pedidoService;
        this.pagamentoService = pagamentoService;
        this.usuarioService = usuarioService;
        this.produtoService = produtoService;
    }

    // pagamento

    // criar pagamento
    public Pagamento criarPagamento(Pagamento pagamento) {

        return pagamentoService.salvar(pagamento);
    }

    // confirmar pagamento
    public Pagamento confirmarPagamento(Long id) {

        return pagamentoService.confirmarPagamento(id);
    }

    // buscar pagamento
    public Optional<Pagamento> buscarPagamento(Long id) {
        return pagamentoService.buscarPorId(id);
    }

}
