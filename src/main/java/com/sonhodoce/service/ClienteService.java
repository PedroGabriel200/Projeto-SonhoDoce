package com.sonhodoce.service;

import com.sonhodoce.dto.AtualizarClienteDTO;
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

    public void atualizar(int id, AtualizarClienteDTO dto) {
        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (dto.email() == null || dto.email().isBlank()) {
            throw new IllegalArgumentException("O email é obrigatório.");
        }
        if (dto.dataNascimento() == null || dto.dataNascimento().isBlank()) {
            throw new IllegalArgumentException("A data de nascimento é obrigatória.");
        }

        clienteRepository.atualizar(
                id,
                dto.nome().trim(),
                dto.email().trim(),
                dto.dataNascimento().trim()
        );
    }
}
