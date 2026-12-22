package com.sonhodoce.dao;

import com.sonhodoce.model.Pagamento;
import org.springframework.stereotype.Component;
import java.sql.*;
import java.util.Optional;
import com.sonhodoce.model.StatusPagamento;
import java.util.ArrayList;
import java.util.List;

@Component
public class PagamentoDAO implements IDAO<Pagamento, Long> {

    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/sonhodoce?currentSchema=sonho_doce_bd2";
    private static final String USUARIO_DB = "admdoce";
    private static final String SENHA_DB = "admdoce";
    private final ConnectionFactory connectionFactory;

    public PagamentoDAO(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    //salvar
    @Override
    public void salvar(Pagamento entidade){
        String sql = "INSERT INTO pagamento (forma_pagamento, valor_pago, data_pagamento, status_pagamento, pedido_id) VALUES (?,?,?,?,?)";

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO_DB, SENHA_DB);
        PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, entidade.getFormaPagamento());
            statement.setBigDecimal(2, entidade.getValorPago());
            statement.setString(4, entidade.getStatus().name());
            statement.setInt(5, entidade.getPedidoId());

                if (entidade.getDataPagamento() == null) {
                    statement.setNull(3, Types.DATE);
                } else {
                    statement.setDate(3, Date.valueOf(entidade.getDataPagamento()));
                }

                statement.executeUpdate();

                ResultSet resultSet = statement.getGeneratedKeys();
                if (resultSet.next()) {
                    entidade.setId(resultSet.getInt(1));
                    }
            }

            catch (SQLException e) {
                throw new RuntimeException("Ocorreu um erro ao salvar o pagamento: " + e.getMessage());
            }
    }

    //buscar por id
    @Override
    public Optional<Pagamento> buscarPorId(int id){
        String sql = "SELECT id_pagamento, forma_pagamento, valor_pago, data_pagamento, status_pagamento, pedido_id FROM pagamento WHERE id_pagamento = ?";

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO_DB, SENHA_DB);
            PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (!resultSet.next()) {
                return Optional.empty();
            }

            Pagamento pagamento = new Pagamento();
            pagamento.setId(resultSet.getInt("id_pagamento"));
            pagamento.setFormaPagamento(resultSet.getString("forma_pagamento"));
            pagamento.setValorPago(resultSet.getBigDecimal("valor_pago"));
            pagamento.setStatus(StatusPagamento.valueOf(resultSet.getString("status_pagamento")));
            pagamento.setPedidoId(resultSet.getInt("pedido_id"));

            Date data = resultSet.getDate("data_pagamento");
            if (data != null) {
                pagamento.setDataPagamento(data.toLocalDate());
            }

            return Optional.of(pagamento);

        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao buscar o pagamento: " + e.getMessage());
        }
    }

    //listar todos
    @Override
    public List<Pagamento> listarTodos() {
        String sql = "SELECT id_pagamento, forma_pagamento, valor_pago, data_pagamento, status_pagamento, pedido_id FROM pagamento";

        List<Pagamento> pagamentos = new ArrayList<>();

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO_DB, SENHA_DB);
            PreparedStatement statement = conexao.prepareStatement(sql)) {

                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()) {
                    Pagamento pagamento = new Pagamento();

                    pagamento.setId(resultSet.getInt("id_pagamento"));
                    pagamento.setFormaPagamento(resultSet.getString("forma_pagamento"));
                    pagamento.setValorPago(resultSet.getBigDecimal("valor_pago"));
                    pagamento.setStatus(StatusPagamento.valueOf(resultSet.getString("status_pagamento")));
                    pagamento.setPedidoId(resultSet.getInt("pedido_id"));

                    Date data = resultSet.getDate("data_pagamento");

                    if(data != null){
                        pagamento.setDataPagamento(data.toLocalDate());
                    }

                    pagamentos.add(pagamento);
                }
            }
        catch (SQLException e) {
           throw new RuntimeException("Ocorreu um erro ao listar os pagamentos: " + e.getMessage());
        }

        return pagamentos;
    }

    //atualizar
    @Override
    public void atualizar(int id, Pagamento entidade){
        String sql = "UPDATE pagamento SET forma_pagamento = ?, valor_pago = ?, data_pagamento = ?, status_pagamento = ?, pedido_id = ? WHERE id_pagamento = ?";

    try (Connection conexao = DriverManager.getConnection(URL, USUARIO_DB, SENHA_DB);
         PreparedStatement statement = conexao.prepareStatement(sql)) {

        statement.setString(1, entidade.getFormaPagamento());
        statement.setBigDecimal(2, entidade.getValorPago());

        if (entidade.getDataPagamento() == null) {
            statement.setNull(3, Types.DATE);
        } else {
            statement.setDate(3, Date.valueOf(entidade.getDataPagamento()));
        }

        statement.setString(4, entidade.getStatus().name());
        statement.setInt(5, entidade.getPedidoId());
        statement.setInt(6, id);

        statement.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException("Ocorreu um erro ao atualizar o pagamento: " + e.getMessage());
    }
    }

    //deletar
    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM pagamento WHERE id_pagamento = ?";

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO_DB, SENHA_DB);
            PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao deletar o pagamento: " + e.getMessage());
        }
    }

    public void registrarPagamentoPago(int pedidoId, String formaPagamento) {
        String sql = """
                    INSERT INTO pagamento (forma_pagamento, valor_pago, data_pagamento, status_pagamento, pedido_id)
                    SELECT ?, valor_total, CURRENT_DATE, 'PAGO', id_pedido
                    FROM pedido
                    WHERE id_pedido = ?
                """;

        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, formaPagamento);
                statement.setInt(2, pedidoId);

                int linhas = statement.executeUpdate();
                if (linhas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Pedido não encontrado para registrar o pagamento.");
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar pagamento: " + e.getMessage(), e);
        }
    }

}
