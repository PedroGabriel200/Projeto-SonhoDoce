package com.sonhodoce.service;

import com.sonhodoce.dto.CadastroClienteDTO;
import com.sonhodoce.model.Cliente;
import com.sonhodoce.repository.ClienteRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public void cadastrar(CadastroClienteDTO dto){
        String senhaHash = encoder.encode(dto.senha());
        Cliente cliente = new Cliente(
                0,
                dto.nome(),
                dto.cpf(),
                dto.dataNascimento(),
                dto.email(),
                senhaHash,
                true,
                false
        );
        clienteRepository.cadastrar(cliente);
    }

    public Cliente buscarPorId(int id) {
        Optional<Cliente> cliente = clienteRepository.buscarPorId(id);
        if (cliente.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }
        return cliente.get();
    }
}
