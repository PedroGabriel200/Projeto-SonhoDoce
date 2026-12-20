package com.sonhodoce.dao;

import com.sonhodoce.model.Endereco;
import com.sonhodoce.model.Telefone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnderecoDAO {
    private final ConnectionFactory connectionFactory;
    public EnderecoDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarEndereco(int usuarioId, Endereco endereco){
        String sql = """
                    INSERT INTO endereco (logradouro, numeroCasa, bairro, cidade, estado, usuario_id) VALUES (?,?,?,?,?,?)
                """;
        try (Connection conexao = connectionFactory.getConnection()){
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, endereco.getLogradouro());
                statement.setString(2, endereco.getNumeroCasa());
                statement.setString(3, endereco.getBairro());
                statement.setString(4, endereco.getCidade());
                statement.setString(5, endereco.getEstado());
                statement.setInt(6, usuarioId);
                statement.executeUpdate();
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir endereço: " + e.getMessage(), e);
        }
    }
}
