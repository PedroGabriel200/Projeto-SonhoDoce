package com.sonhodoce.dao;

import com.sonhodoce.model.Funcionario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FuncionarioDAO {
    private final ConnectionFactory connectionFactory;
    public FuncionarioDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarFuncionario(Funcionario funcionario){
        String sql = """
                    WITH novo_usuario as (
                        INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)
                        RETURNING id
                    )
                    INSERT INTO funcionario (usuario_id, cargo, nivelAcesso)
                    SELECT id, ?, ? FROM novo_usuario;
                """;
        try (Connection conexao = connectionFactory.getConnection()){
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, funcionario.getNome());
                statement.setString(2, funcionario.getCpf());
                statement.setDate(3, java.sql.Date.valueOf(funcionario.getDataNascimento()));
                statement.setString(4, funcionario.getEmail());
                statement.setString(5, funcionario.getSenhaHash());
                statement.setBoolean(6, funcionario.isAtivo());
                statement.setString(7, funcionario.getCargo());
                statement.setString(8, String.valueOf(funcionario.getNivelAcesso()));
                statement.executeUpdate();
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir funcionario: " + e.getMessage(), e);
        }
    }
}
