package com.sonhodoce.service;

import com.sonhodoce.dto.LoginDTO;
import com.sonhodoce.exception.CredenciaisInvalidasException;
import com.sonhodoce.model.Cliente;
import com.sonhodoce.model.Funcionario;
import com.sonhodoce.model.Usuario;
import com.sonhodoce.repository.ClienteRepository;
import com.sonhodoce.repository.FuncionarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {
    private final ClienteRepository clienteRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginService(ClienteRepository clienteRepository, FuncionarioRepository funcionarioRepository){
        this.clienteRepository = clienteRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public Usuario realizarLogin(String email, String senha){
        Optional<Cliente> cliente = clienteRepository.buscarPorEmail(email);
        if(cliente.isPresent()){
            return validar(cliente.get(), senha);
        }
        Optional<Funcionario> funcionario = funcionarioRepository.buscarPorEmail(email);
        if(funcionario.isPresent()){
            return validar(funcionario.get(), senha);
        }
        throw new CredenciaisInvalidasException();
    }

    private Usuario validar(Usuario usuario, String senha){
        if(!encoder.matches(senha, usuario.getSenhaHash())){
            throw new CredenciaisInvalidasException();
        }
        if(!usuario.isAtivo()){
            throw new IllegalStateException("Usuário inativo");
        }
        return usuario;
    }
}
