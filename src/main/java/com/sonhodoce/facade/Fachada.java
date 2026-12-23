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

//    private final PagamentoService pagamentoService;
    private final ProdutoService produtoService;
    private final ClienteService clienteService;
    private final FuncionarioService funcionarioService;
    private final LoginService loginService;
    private final TelefoneService telefoneService;
    private final EnderecoService enderecoService;
    private final PedidoService pedidoService;
    private final PagamentoService pagamentoService;
    private final UsuarioService usuarioService;
    
    public Fachada(
//            PagamentoService pagamentoService,
            ProdutoService produtoService,
            ClienteService clienteService,
            FuncionarioService funcionarioService,
            LoginService loginService,
            TelefoneService telefoneService,
            EnderecoService enderecoService,
            PedidoService pedidoService,
            PagamentoService pagamentoService,
            UsuarioService usuarioService
            ) {
//        this.pagamentoService = pagamentoService;
        this.produtoService = produtoService;
        this.clienteService = clienteService;
        this.funcionarioService = funcionarioService;
        this.loginService = loginService;
        this.telefoneService = telefoneService;
        this.enderecoService = enderecoService;
        this.pedidoService = pedidoService;
        this.pagamentoService = pagamentoService;
        this.usuarioService = usuarioService;
    }

    // produto

    public Produto cadastrarProduto(ProdutoDTO dto) {
        return produtoService.cadastrar(dto);
    }

    public Optional<Produto> buscarProduto(int id) {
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

    public Produto atualizarProduto(int id, ProdutoDTO dto) {
        return produtoService.atualizar(id, dto);
    }

    public Produto desativarProduto(int id) {
        return produtoService.desativar(id);
    }

    public void deletarProduto(int id) {
        produtoService.deletar(id);
    }

    public boolean removerProduto(int id) {
        return produtoService.remover(id);
    }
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
                cliente.getDataNascimento() != null ? cliente.getDataNascimento().toString() : null,
                cliente.isFidelizado());
    }

    public void cadastrarCliente(CadastroClienteDTO dto){
        clienteService.cadastrar(dto);
    }

    public void cadastrarFuncionario(CadastroFuncionarioDTO dto){
        funcionarioService.cadastrar(dto);
    }

    public List<FuncionarioResumoDTO> listarFuncionarios() {
        return funcionarioService.listarAtivos();
    }

    public boolean removerFuncionario(int id) {
        return funcionarioService.remover(id);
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

    public void cadastrarTelefone(int usuarioId, TelefoneDTO dto) {
        telefoneService.cadastrar(usuarioId, dto);
    }

    public List<Telefone> listarTelefones(int usuarioId) {
        return telefoneService.listarPorUsuario(usuarioId);
    }

    public void atualizarTelefone(int usuarioId, int telefoneId, TelefoneDTO dto) {
        telefoneService.atualizar(usuarioId, telefoneId, dto);
    }

    public void atualizarEndereco(int usuarioId, int enderecoId, EnderecoDTO dto) {
        enderecoService.atualizar(usuarioId, enderecoId, dto);
    }

    public void atualizarCliente(int id, AtualizarClienteDTO dto) {
        clienteService.atualizar(id, dto);
    }

    public List<Endereco> listarEnderecos(int usuarioId) {
        return enderecoService.listarPorUsuario(usuarioId);
    }

    public int cadastrarPedido(CadastroPedidoDTO dto) {
        return pedidoService.cadastrar(dto);
    }

    public List<PedidoResumoDTO> listarPedidosDoCliente(int clienteId) {
        return pedidoService.listarPorCliente(clienteId);
    }

    public List<PedidoResumoDTO> listarPedidosPendentes() {
        return pedidoService.listarPendentes();
    }

    public List<PedidoResumoDTO> listarPedidosAprovados() {
        return pedidoService.listarAprovados();
    }

    public void atualizarStatusPedido(int pedidoId, AtualizarStatusPedidoDTO dto) {
        pedidoService.atualizarStatus(pedidoId, dto);
    }

    public void registrarPagamentoPago(CadastroPagamentoDTO dto) {
        pagamentoService.registrarPago(dto);
    }

    public Usuario salvarUsuario(Usuario usuario) {
        return usuarioService.salvar(usuario);
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        return usuarioService.buscarPorId(id);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioService.listarTodos();
    }

    public Usuario atualizarUsuario(Long id, Usuario usuario) {
        return usuarioService.atualizar(id, usuario);
    }

    public void deletarUsuario(Long id) {
        usuarioService.deletar(id);
    }
}
