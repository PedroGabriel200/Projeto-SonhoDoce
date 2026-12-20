package com.sonhodoce.dao;

import com.sonhodoce.model.Cliente;
import java.sql.*;

public class ClienteDAO{
    private final ConnectionFactory connectionFactory;
    public ClienteDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarCliente(Cliente cliente){
        String sql = """
                BEGIN;
                    WITH novo_usuario as (
                        INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)
                        RETURNING id
                    )
                    INSERT INTO cliente (id, fidelizado)
                    SELECT id, ? FROM novo_usuario;
                COMMIT;
                """;
        try (Connection conexao = connectionFactory.getConnection()){
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, cliente.getNome());
                statement.setString(2, cliente.getCpf());
                statement.setDate(3, java.sql.Date.valueOf(cliente.getDataNascimento()));
                statement.setString(4, cliente.getEmail());
                statement.setString(5, cliente.getSenhaHash());
                statement.setBoolean(6, cliente.isAtivo());
                statement.setBoolean(7, cliente.isFidelizado());
                statement.executeUpdate();
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir cliente: " + e.getMessage(), e);
        }
    }
}
