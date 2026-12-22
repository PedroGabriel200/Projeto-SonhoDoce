package com.sonhodoce.dao;

import com.sonhodoce.model.Cliente;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.Optional;

@Component
public class ClienteDAO{
    private final ConnectionFactory connectionFactory;
    public ClienteDAO(ConnectionFactory connectionFactory){
        this.connectionFactory = connectionFactory;
    }
    public void cadastrarCliente(Cliente cliente){
        String sql = """
                    WITH novo_usuario as (
                        INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)
                        RETURNING id
                    ),
                    novo_cliente AS (
                        INSERT INTO cliente (usuario_id, fidelizado)
                        SELECT id, ? FROM novo_usuario 
                    ),
                    novo_telefone AS (
                        INSERT INTO telefone (ddd, numero, tipo, usuario_id)
                        SELECT '', '', '', id FROM novo_usuario
                    )
                    INSERT INTO endereco (numerocasa, logradouro, bairro, cidade, estado, usuario_id)
                    SELECT '', '', '', '', '', id FROM novo_usuario;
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

    public Optional<Cliente> buscarClientePorEmail(String email){
        String sql = """
                    SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, 
                    c.fidelizado
                    FROM usuario u
                    JOIN cliente c ON c.usuario_id = u.id
                    WHERE u.email = ?
                """;
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)){
                statement.setString(1, email);
                ResultSet resultSet = statement.executeQuery();
                if(resultSet.next()){
                    Cliente cliente = new Cliente(
                            resultSet.getInt("id"),
                            resultSet.getString("nome"),
                            resultSet.getString("cpf"),
                            String.valueOf(resultSet.getDate("dataNascimento")),
                            resultSet.getString("email"),
                            resultSet.getString("senhaHash"),
                            resultSet.getBoolean("ativo"),
                            resultSet.getBoolean("fidelizado"));
                    return Optional.of(cliente);
                } else {
                    return Optional.empty();
                }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cliente por email: " + e.getMessage(), e);
        }
    }

    public Optional<Cliente> buscarClientePorId(int id){
        String sql = """
                    SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo,
                    c.fidelizado
                    FROM usuario u
                    JOIN cliente c ON c.usuario_id = u.id
                    WHERE u.id = ?
                """;
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)){
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                Cliente cliente = new Cliente(
                        resultSet.getInt("id"),
                        resultSet.getString("nome"),
                        resultSet.getString("cpf"),
                        String.valueOf(resultSet.getDate("dataNascimento")),
                        resultSet.getString("email"),
                        resultSet.getString("senhaHash"),
                        resultSet.getBoolean("ativo"),
                        resultSet.getBoolean("fidelizado"));
                return Optional.of(cliente);
            } else {
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cliente por id: " + e.getMessage(), e);
        }
    }

    public void atualizarCliente(int id, String nome, String email, String dataNascimento) {
        String sql = """
                UPDATE usuario
                SET nome = ?, email = ?, dataNascimento = ?
                WHERE id = ?
            """;
        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, nome);
                statement.setString(2, email);
                statement.setDate(3, java.sql.Date.valueOf(dataNascimento));
                statement.setInt(4, id);

                int linhasAfetadas = statement.executeUpdate();
                if (linhasAfetadas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Cliente não encontrado.");
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar cliente: " + e.getMessage(), e);
        }
    }
}
