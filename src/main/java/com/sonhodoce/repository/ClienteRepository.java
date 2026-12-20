package com.sonhodoce.repository;

import com.sonhodoce.dao.ClienteDAO;
import com.sonhodoce.dao.UsuarioDAO;
import com.sonhodoce.model.Cliente;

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
}
