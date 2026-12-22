package com.sonhodoce.repository;

import com.sonhodoce.dao.EnderecoDAO;
import com.sonhodoce.model.Endereco;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EnderecoRepository {
    private final EnderecoDAO enderecoDAO;

    public EnderecoRepository(EnderecoDAO enderecoDAO) {
        this.enderecoDAO = enderecoDAO;
    }

    public void atualizar(int usuarioId, int enderecoId, Endereco endereco) {
        enderecoDAO.atualizarEndereco(usuarioId, enderecoId, endereco);
    }

    public List<Endereco> buscarPorUsuario(int usuarioId) {
        return enderecoDAO.buscarEnderecos(usuarioId);
    }
}
