package com.sonhodoce.dao;

import com.sonhodoce.model.Telefone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TelefoneDAO {
    private final ConnectionFactory connectionFactory;
    public TelefoneDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarTelefone(int usuarioId, Telefone telefone){
        String sql = """
                    INSERT INTO telefone (ddd, numero, tipo, usuario_id) VALUES (?,?,?,?)
                """;
        try (Connection conexao = connectionFactory.getConnection()){
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, telefone.getDdd());
                statement.setString(2, telefone.getNumero());
                statement.setString(3, telefone.getTipo());
                statement.setInt(4, usuarioId);
                statement.executeUpdate();
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir telefone: " + e.getMessage(), e);
        }
    }
}
