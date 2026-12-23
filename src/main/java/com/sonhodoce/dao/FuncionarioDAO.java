package com.sonhodoce.dao;

import com.sonhodoce.dto.FuncionarioResumoDTO;
import com.sonhodoce.model.Funcionario;
import com.sonhodoce.model.NivelAcesso;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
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
                    ),
                    novo_funcionario AS (
                        INSERT INTO funcionario (usuario_id, cargo, nivelAcesso)
                        SELECT id, ?, ? FROM novo_usuario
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

    public Optional<Funcionario> buscarFuncionarioPorEmail(String email){
        String sql = """
                    SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, 
                    f.cargo, f.nivelAcesso
                    FROM usuario u
                    JOIN funcionario f ON f.usuario_id = u.id
                    WHERE u.email = ?
                """;
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)){
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                Funcionario funcionario = new Funcionario(
                        resultSet.getInt("id"),
                        resultSet.getString("nome"),
                        resultSet.getString("cpf"),
                        String.valueOf(resultSet.getDate("dataNascimento")),
                        resultSet.getString("email"),
                        resultSet.getString("senhaHash"),
                        resultSet.getBoolean("ativo"),
                        resultSet.getString("cargo"),
                        NivelAcesso.valueOf(resultSet.getString("nivelAcesso"))
                        );
                return Optional.of(funcionario);
            } else {
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar funcionario por email: " + e.getMessage(), e);
        }
    }

    public List<FuncionarioResumoDTO> listarFuncionariosAtivos() {
        String sql = """
                SELECT u.id, u.nome, f.cargo, f.nivelAcesso
                FROM usuario u
                JOIN funcionario f ON f.usuario_id = u.id
                WHERE u.ativo = true
                ORDER BY u.nome ASC
                """;
        List<FuncionarioResumoDTO> funcionarios = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                funcionarios.add(new FuncionarioResumoDTO(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cargo"),
                        rs.getString("nivelAcesso")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar funcionários: " + e.getMessage(), e);
        }
        return funcionarios;
    }

    public boolean removerFuncionario(int id) {
        String sqlExiste = "SELECT 1 FROM funcionario WHERE usuario_id = ?";
        String sqlTemPedido = "SELECT 1 FROM pedido WHERE funcionario_id = ? LIMIT 1";
        String sqlDesativar = "UPDATE usuario SET ativo = false WHERE id = ?";

        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try {
                try (PreparedStatement stmtExiste = conexao.prepareStatement(sqlExiste)) {
                    stmtExiste.setInt(1, id);
                    try (ResultSet rs = stmtExiste.executeQuery()) {
                        if (!rs.next()) {
                            conexao.rollback();
                            throw new IllegalArgumentException("Funcionário não encontrado.");
                        }
                    }
                }

                boolean possuiPedidos;
                try (PreparedStatement stmtPedido = conexao.prepareStatement(sqlTemPedido)) {
                    stmtPedido.setInt(1, id);
                    try (ResultSet rs = stmtPedido.executeQuery()) {
                        possuiPedidos = rs.next();
                    }
                }

                if (possuiPedidos) {
                    try (PreparedStatement stmtDesativar = conexao.prepareStatement(sqlDesativar)) {
                        stmtDesativar.setInt(1, id);
                        stmtDesativar.executeUpdate();
                    }
                    conexao.commit();
                    return false;
                }

                String[] comandosDelete = {
                        "DELETE FROM telefone WHERE usuario_id = ?",
                        "DELETE FROM endereco WHERE usuario_id = ?",
                        "DELETE FROM funcionario WHERE usuario_id = ?",
                        "DELETE FROM usuario WHERE id = ?"
                };
                for (String cmd : comandosDelete) {
                    try (PreparedStatement stmt = conexao.prepareStatement(cmd)) {
                        stmt.setInt(1, id);
                        stmt.executeUpdate();
                    }
                }
                conexao.commit();
                return true;
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover funcionário: " + e.getMessage(), e);
        }
    }
}
