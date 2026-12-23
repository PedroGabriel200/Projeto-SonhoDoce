package com.sonhodoce.repository;

import com.sonhodoce.dao.FuncionarioDAO;
import com.sonhodoce.dto.FuncionarioResumoDTO;
import com.sonhodoce.model.Funcionario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FuncionarioRepository {
    private final FuncionarioDAO funcionarioDAO;

    public FuncionarioRepository(FuncionarioDAO funcionarioDAO) {
        this.funcionarioDAO = funcionarioDAO;
    }

    public void cadastrar(Funcionario funcionario){
        funcionarioDAO.cadastrarFuncionario(funcionario);
    }

    public Optional<Funcionario> buscarPorEmail(String email) {
        return funcionarioDAO.buscarFuncionarioPorEmail(email);
    }

    public List<FuncionarioResumoDTO> listarAtivos() {
        return funcionarioDAO.listarFuncionariosAtivos();
    }

    public boolean remover(int id) {
        return funcionarioDAO.removerFuncionario(id);
    }
}
