package com.sonhodoce.facade;

import com.sonhodoce.model.NivelAcesso;
import com.sonhodoce.model.Usuario;
import com.sonhodoce.model.Pagamento;
import com.sonhodoce.model.Produto;
import com.sonhodoce.model.TipoProduto;
import com.sonhodoce.service.PagamentoService;
import com.sonhodoce.service.PedidoService;
import com.sonhodoce.service.ProdutoService;
import com.sonhodoce.service.UsuarioService;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Fachada {

    private final PedidoService pedidoService;
    private final PagamentoService pagamentoService;
    private final UsuarioService usuarioService;
    private final ProdutoService produtoService;

    public enum TipoUsuario { CLIENTE, FUNCIONARIO }
    public record TelefoneDTO(String ddd, String numero, String tipo) {}
    public record EnderecoDTO(String logradouro, String numeroCasa, String bairro, String cidade, String estado) {}
    public record UsuarioCadastroDTO(
            TipoUsuario tipo,
            String nome,
            String cpf,
            String dataNascimento,
            String email,
            String senha,
            boolean fidelizado, // cliente
            String cargo, // funcionario
            NivelAcesso nivelAcesso, // funcionario
            List<TelefoneDTO> telefones,
            List<EnderecoDTO> enderecos) {}
    public record LoginDTO(String email, String senha) {}
    public record ProdutoDTO(
            String nome,
            TipoProduto tipo,
            String sabor,
            String tamanho,
            String categoria,
            BigDecimal valorUnitario,
            boolean ativo) {}

    public Fachada(PedidoService pedidoService,
            PagamentoService pagamentoService,
            UsuarioService usuarioService,
            ProdutoService produtoService) {
        this.pedidoService = pedidoService;
        this.pagamentoService = pagamentoService;
        this.usuarioService = usuarioService;
        this.produtoService = produtoService;
    }

    public Usuario cadastrarUsuario(UsuarioCadastroDTO dto) {
        return usuarioService.cadastrar(dto);
    }

    public Usuario login(LoginDTO dto) {
        return usuarioService.login(dto.email(), dto.senha());
    }

    // produto

    public Produto cadastrarProduto(ProdutoDTO dto) {
        return produtoService.cadastrar(dto);
    }

    public Optional<Produto> buscarProduto(Long id) {
        return produtoService.buscarPorId(id);
    }

    public List<Produto> listarProdutos() {
        return produtoService.listarTodos();
    }

    // cardápio: só os produtos ativos
    public List<Produto> listarProdutosAtivos() {
        return produtoService.listarAtivos();
    }

    public List<Produto> listarProdutosPorTipo(TipoProduto tipo) {
        return produtoService.listarPorTipo(tipo);
    }

    public Produto atualizarProduto(Long id, ProdutoDTO dto) {
        return produtoService.atualizar(id, dto);
    }

    public Produto desativarProduto(Long id) {
        return produtoService.desativar(id);
    }

    public void deletarProduto(Long id) {
        produtoService.deletar(id);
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
