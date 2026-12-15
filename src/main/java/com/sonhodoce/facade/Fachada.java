package com.sonhodoce.facade;

import com.sonhodoce.model.NivelAcesso;
import com.sonhodoce.model.Usuario;
import com.sonhodoce.service.PagamentoService;
import com.sonhodoce.service.PedidoService;
import com.sonhodoce.service.ProdutoService;
import com.sonhodoce.service.UsuarioService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Fachada {

    private final PedidoService pedidoService;
    private final PagamentoService pagamentoService;
    private final UsuarioService usuarioService;
    private final ProdutoService produtoService;

    private enum TipoUsuario { CLIENTE, FUNCIONARIO }
    private record TelefoneDTO(String ddd, String numero, String tipo) {}
    private record EnderecoDTO(String logradouro, String numeroCasa, String bairro, String cidade, String estado) {}
    private record UsuarioCadastroDTO(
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

    public Fachada(PedidoService pedidoService,
                   PagamentoService pagamentoService,
                   UsuarioService usuarioService,
                   ProdutoService produtoService) {
        this.pedidoService = pedidoService;
        this.pagamentoService = pagamentoService;
        this.usuarioService = usuarioService;
        this.produtoService = produtoService;
    }

    public Usuario cadastrarUsuario(Usuario usuario, String senhaPura) {
        return usuarioService.cadastrar(usuario, senhaPura);
    }
}
