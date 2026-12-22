package com.sonhodoce.repository;

import com.sonhodoce.dao.ClienteDAO;
import com.sonhodoce.model.Cliente;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ClienteRepository {
    private final ClienteDAO clienteDAO;

    public ClienteRepository(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void cadastrar(Cliente cliente){
        clienteDAO.cadastrarCliente(cliente);
    }

    public Optional<Cliente> buscarPorEmail(String email) {
        return clienteDAO.buscarClientePorEmail(email);
    }

    public Optional<Cliente> buscarPorId(int id) {
        return clienteDAO.buscarClientePorId(id);
    }

    public void atualizar(int id, String nome, String email, String dataNascimento) {
        clienteDAO.atualizarCliente(id, nome, email, dataNascimento);
    }
}
