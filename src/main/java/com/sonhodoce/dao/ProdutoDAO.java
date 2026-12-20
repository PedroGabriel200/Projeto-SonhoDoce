package com.sonhodoce.dao;

import com.sonhodoce.model.Produto;
import com.sonhodoce.model.TipoProduto;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Este DAO só acessa a tabela produto (um DAO por tabela).
@Component
public class ProdutoDAO implements IDAO<Produto, Long> {

    private static final String COLUNAS =
            "id_produto, nome_produto, tipo_produto, sabor, tamanho, categoria, valor_unitario, ativo";

    @Override
    public void salvar(Produto produto) {
        String sql = """
                INSERT INTO produto (nome_produto, tipo_produto, sabor, tamanho, categoria, valor_unitario, ativo)
                VALUES (?,?,?,?,?,?,?)
                """;
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(statement, produto);
            statement.executeUpdate();

            ResultSet resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                produto.setId(resultSet.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o produto: " + e.getMessage());
        }
    }

    @Override
    public Optional<Produto> buscarPorId(int id) {
        String sql = "SELECT " + COLUNAS + " FROM produto WHERE id_produto = ?";
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (!resultSet.next()) {
                return Optional.empty();
            }
            return Optional.of(montarProduto(resultSet));
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao buscar o produto: " + e.getMessage());
        }
    }

    @Override
    public List<Produto> listarTodos() {
        String sql = "SELECT " + COLUNAS + " FROM produto ORDER BY id_produto";
        return listar(sql);
    }

    // só os produtos que aparecem no cardápio
    public List<Produto> listarAtivos() {
        String sql = "SELECT " + COLUNAS + " FROM produto WHERE ativo = true ORDER BY id_produto";
        return listar(sql);
    }

    public List<Produto> listarPorTipo(TipoProduto tipo) {
        String sql = "SELECT " + COLUNAS + " FROM produto WHERE tipo_produto = ? AND ativo = true ORDER BY id_produto";
        List<Produto> produtos = new ArrayList<>();
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setString(1, tipo.name().toLowerCase());
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                produtos.add(montarProduto(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao buscar os produtos: " + e.getMessage());
        }
        return produtos;
    }

    @Override
    public void atualizar(int id, Produto produto) {
        String sql = """
                UPDATE produto SET nome_produto = ?, tipo_produto = ?, sabor = ?, tamanho = ?,
                       categoria = ?, valor_unitario = ?, ativo = ?
                WHERE id_produto = ?
                """;
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            preencher(statement, produto);
            statement.setInt(8, id);
            statement.executeUpdate();
            produto.setId(id);
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao atualizar o produto: " + e.getMessage());
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM produto WHERE id_produto = ?";
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            // 23503 = o produto já está em algum pedido (chave estrangeira em pedido_produto)
            if ("23503".equals(e.getSQLState())) {
                throw new RuntimeException("O produto já está em pedidos e não pode ser apagado, desative ele");
            }
            throw new RuntimeException("Ocorreu um erro ao deletar o produto: " + e.getMessage());
        }
    }

    private List<Produto> listar(String sql) {
        List<Produto> produtos = new ArrayList<>();
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                produtos.add(montarProduto(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao buscar os produtos: " + e.getMessage());
        }
        return produtos;
    }

    private void preencher(PreparedStatement statement, Produto produto) throws SQLException {
        statement.setString(1, produto.getNome());
        statement.setString(2, produto.getTipo().name().toLowerCase()); // no banco fica em minúsculo
        statement.setString(3, produto.getSabor());
        statement.setString(4, produto.getTamanho());
        statement.setString(5, produto.getCategoria());
        statement.setBigDecimal(6, produto.getValorUnitario());
        statement.setBoolean(7, produto.isAtivo());
    }

    private Produto montarProduto(ResultSet resultSet) throws SQLException {
        return new Produto(
                resultSet.getInt("id_produto"),
                resultSet.getString("nome_produto"),
                TipoProduto.valueOf(resultSet.getString("tipo_produto").toUpperCase()),
                resultSet.getString("sabor"),
                resultSet.getString("tamanho"),
                resultSet.getString("categoria"),
                resultSet.getBigDecimal("valor_unitario"),
                resultSet.getBoolean("ativo"));
    }
}
