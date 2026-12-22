package com.sonhodoce.dao;

import com.sonhodoce.model.Endereco;
import com.sonhodoce.model.Telefone;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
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

    public List<Telefone> buscarTelefones(int usuarioId){
        String sql = """
                    SELECT id_telefone, ddd, numero, tipo, usuario_id
                    FROM telefone
                    WHERE usuario_id = ?
                """;
        List<Telefone> telefones = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)){
            statement.setInt(1, usuarioId);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                Telefone telefone = new Telefone(
                        resultSet.getInt("id_telefone"),
                        resultSet.getString("ddd"),
                        resultSet.getString("numero"),
                        resultSet.getString("tipo"),
                        resultSet.getInt("usuario_id")
                );
                telefones.add(telefone);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar telefone por id do usuario: " + e.getMessage(), e);
        }
        return telefones;
    }

    public void atualizarTelefone(int usuarioId, int telefoneId, Telefone telefone) {
        String sql = """
                UPDATE telefone
                SET ddd = ?, numero = ?, tipo = ?
                WHERE id_telefone = ? AND usuario_id = ?
            """;
        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, telefone.getDdd());
                statement.setString(2, telefone.getNumero());
                statement.setString(3, telefone.getTipo());
                statement.setInt(4, telefoneId);
                statement.setInt(5, usuarioId);

                int linhasAfetadas = statement.executeUpdate();
                if (linhasAfetadas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Telefone não encontrado para este usuário.");
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar telefone: " + e.getMessage(), e);
        }
    }
}
