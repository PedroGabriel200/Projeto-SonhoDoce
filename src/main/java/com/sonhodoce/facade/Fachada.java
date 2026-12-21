package com.sonhodoce.facade;

import com.sonhodoce.dto.CadastroClienteDTO;
import com.sonhodoce.dto.CadastroFuncionarioDTO;
import com.sonhodoce.dto.LoginDTO;
import com.sonhodoce.dto.LoginRespostaDTO;
import com.sonhodoce.model.Funcionario;
import com.sonhodoce.model.NivelAcesso;
import com.sonhodoce.model.Usuario;
import com.sonhodoce.model.Pagamento;
import com.sonhodoce.service.*;

import java.util.Optional;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Fachada {

    //private final PedidoService pedidoService;
    //private final PagamentoService pagamentoService;
    //private final ProdutoService produtoService;
    private final ClienteService clienteService;
    private final FuncionarioService funcionarioService;
    private final LoginService loginService;

    public Fachada(
            //PedidoService pedidoService,
            // pagamentoService,
            //UsuarioService usuarioService,
            //ProdutoService produtoService,
            ClienteService clienteService,
            FuncionarioService funcionarioService,
            LoginService loginService
            ) {
        //this.pedidoService = pedidoService;
        //this.pagamentoService = pagamentoService;
        //this.usuarioService = usuarioService;
        //this.produtoService = produtoService;
        this.clienteService = clienteService;
        this.funcionarioService = funcionarioService;
        this.loginService = loginService;
    }
//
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
