package com.sonhodoce.dao;

import com.sonhodoce.model.Cliente;
import com.sonhodoce.model.Endereco;
import com.sonhodoce.model.Telefone;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class EnderecoDAO {
    private final ConnectionFactory connectionFactory;
    public EnderecoDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarEndereco(int usuarioId, Endereco endereco){
        String sql = """
                    INSERT INTO endereco (logradouro, numerocasa, bairro, cidade, estado, usuario_id) VALUES (?,?,?,?,?,?)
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

    public List<Endereco> buscarEnderecos(int usuarioId){
        String sql = """
                    SELECT id_endereco, logradouro, numerocasa, bairro, cidade, estado, usuario_id 
                    FROM endereco
                    WHERE usuario_id = ?
                """;
        List<Endereco> enderecos = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)){
            statement.setInt(1, usuarioId);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                Endereco endereco = new Endereco(
                        resultSet.getInt("id_endereco"),
                        resultSet.getString("logradouro"),
                        resultSet.getString("numerocasa"),
                        resultSet.getString("bairro"),
                        resultSet.getString("cidade"),
                        resultSet.getString("estado"),
                        resultSet.getInt("usuario_id")
                        );
                enderecos.add(endereco);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar endereco por id do usuario: " + e.getMessage(), e);
        }
        return enderecos;
    }

    public void atualizarEndereco(int usuarioId, int enderecoId, Endereco endereco) {
        String sql = """
                    UPDATE endereco
                    SET logradouro = ?, numerocasa = ?, bairro = ?, cidade = ?, estado = ?
                    WHERE id_endereco = ? AND usuario_id = ?
                """;
        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, endereco.getLogradouro());
                statement.setString(2, endereco.getNumeroCasa());
                statement.setString(3, endereco.getBairro());
                statement.setString(4, endereco.getCidade());
                statement.setString(5, endereco.getEstado());
                statement.setInt(6, enderecoId);
                statement.setInt(7, usuarioId);

                int linhasAfetadas = statement.executeUpdate();
                if (linhasAfetadas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Endereço não encontrado para este usuário.");
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar endereço: " + e.getMessage(), e);
        }
    }
}
