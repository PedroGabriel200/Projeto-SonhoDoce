package com.sonhodoce.facade;

import com.sonhodoce.service.*;
import com.sonhodoce.model.*;
import com.sonhodoce.dto.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Fachada {

//    private final PedidoService pedidoService;
//    private final PagamentoService pagamentoService;
    private final ProdutoService produtoService;
    private final ClienteService clienteService;
    private final FuncionarioService funcionarioService;
    private final LoginService loginService;
    
    public Fachada(
//            PedidoService pedidoService,
//            PagamentoService pagamentoService,
            ProdutoService produtoService,
            ClienteService clienteService,
            FuncionarioService funcionarioService,
            LoginService loginService
            ) {
//        this.pedidoService = pedidoService;
//        this.pagamentoService = pagamentoService;
        this.produtoService = produtoService;
        this.clienteService = clienteService;
        this.funcionarioService = funcionarioService;
        this.loginService = loginService;
    }

//    // produto
//
//    public Produto cadastrarProduto(ProdutoDTO dto) {
//        return produtoService.cadastrar(dto);
//    }
//
//    public Optional<Produto> buscarProduto(Long id) {
//        return produtoService.buscarPorId(id);
//    }

    public List<Produto> listarProdutos() {
        return produtoService.listarTodos();
    }

    // cardápio: só os produtos ativos
    public List<Produto> listarProdutosAtivos() {
        return produtoService.listarAtivos();
    }
//
//    public List<Produto> listarProdutosPorTipo(TipoProduto tipo) {
//        return produtoService.listarPorTipo(tipo);
//    }
//
//    public Produto atualizarProduto(Long id, ProdutoDTO dto) {
//        return produtoService.atualizar(id, dto);
//    }
//
//    public Produto desativarProduto(Long id) {
//        return produtoService.desativar(id);
//    }
//
//    public void deletarProduto(Long id) {
//        produtoService.deletar(id);
//    }
//    // pagamento
//
//    // criar pagamento
//    public Pagamento criarPagamento(Pagamento pagamento) {
//
//        return pagamentoService.salvar(pagamento);
//    }
//
//    // confirmar pagamento
//    public Pagamento confirmarPagamento(Long id) {
//
//        return pagamentoService.confirmarPagamento(id);
//    }
//
//    // buscar pagamento
//    public Optional<Pagamento> buscarPagamento(Long id) {
//        return pagamentoService.buscarPorId(id);
//    }

    public ClienteRespostaDTO buscarClientePorId(int id) {
        Cliente cliente = clienteService.buscarPorId(id);
        return new ClienteRespostaDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCpf(),
                cliente.getDataNascimento(),
                cliente.isFidelizado());
    }

    public void cadastrarCliente(CadastroClienteDTO dto){
        clienteService.cadastrar(dto);
    }

    public void cadastrarFuncionario(CadastroFuncionarioDTO dto){
        funcionarioService.cadastrar(dto);
    }

    public LoginRespostaDTO login(LoginDTO dto) {
        Usuario usuario = loginService.realizarLogin(dto.email(), dto.senha());
        String tipo;
        String nivel;

        if (usuario instanceof Funcionario) {
            Funcionario funcionario = (Funcionario) usuario;
            tipo = "FUNCIONARIO";
            nivel = funcionario.getNivelAcesso().name();
        } else {
            tipo = "CLIENTE";
            nivel = null;
        }

        return new LoginRespostaDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                tipo,
                nivel);
    }
}
