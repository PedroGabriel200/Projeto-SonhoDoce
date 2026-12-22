package com.sonhodoce.repository;

import com.sonhodoce.dao.TelefoneDAO;
import com.sonhodoce.model.Telefone;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TelefoneRepository {
    private final TelefoneDAO telefoneDAO;

    public TelefoneRepository(TelefoneDAO telefoneDAO){
        this.telefoneDAO = telefoneDAO;
    }
    public void cadastrar(int usuarioId, Telefone telefone) {
        telefoneDAO.cadastrarTelefone(usuarioId, telefone);
    }

    public List<Telefone> buscarPorId(int usuarioId) {
        return telefoneDAO.buscarTelefones(usuarioId);
    }

    public void atualizar(int usuarioId, int telefoneId, Telefone telefone) {
        telefoneDAO.atualizarTelefone(usuarioId, telefoneId, telefone);
    }
}
