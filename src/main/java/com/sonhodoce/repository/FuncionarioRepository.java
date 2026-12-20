package com.sonhodoce.repository;

import com.sonhodoce.dao.FuncionarioDAO;
import com.sonhodoce.model.Funcionario;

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
}
