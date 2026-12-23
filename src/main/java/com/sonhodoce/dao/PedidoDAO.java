package com.sonhodoce.dao;

import com.sonhodoce.dto.CadastroPedidoDTO;
import com.sonhodoce.dto.PedidoResumoDTO;
import com.sonhodoce.model.ItemPedido;
import com.sonhodoce.model.Pedido;
import com.sonhodoce.model.StatusPedido;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class PedidoDAO {
    private final ConnectionFactory connectionFactory;

    public PedidoDAO(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public int cadastrarPedido(Pedido pedido) {
        String sqlPedido = """
                    INSERT INTO pedido (data_entrega, status_pedido, tipo_entrega, desconto, observacao, cliente_id, endereco_id)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    RETURNING id_pedido
                """;

        String sqlItem = """
                    INSERT INTO pedido_produto (pedido_id, produto_id, quantidade, preferencias)
                    VALUES (?, ?, ?, ?)
                """;

        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try {
                int pedidoId;

                try (PreparedStatement stmtPedido = conexao.prepareStatement(sqlPedido)) {
                    if (pedido.getDataEntrega() != null && !pedido.getDataEntrega().isBlank()) {
                        stmtPedido.setDate(1, Date.valueOf(pedido.getDataEntrega().trim()));
                    } else {
                        stmtPedido.setNull(1, Types.DATE);
                    }

                    stmtPedido.setString(2, pedido.getStatusPedido().name());
                    stmtPedido.setString(3, pedido.getTipoEntrega().name());
                    stmtPedido.setBigDecimal(4, pedido.getDesconto());

                    if (pedido.getObservacao() != null && !pedido.getObservacao().isBlank()) {
                        stmtPedido.setString(5, pedido.getObservacao().trim());
                    } else {
                        stmtPedido.setNull(5, Types.VARCHAR);
                    }

                    stmtPedido.setInt(6, pedido.getClienteId());

                    if (pedido.getEnderecoId() != null) {
                        stmtPedido.setInt(7, pedido.getEnderecoId());
                    } else {
                        stmtPedido.setNull(7, Types.INTEGER);
                    }

                    try (ResultSet rs = stmtPedido.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Não foi possível obter o id do pedido criado.");
                        }
                        pedidoId = rs.getInt("id_pedido");
                    }
                }

                try (PreparedStatement stmtItem = conexao.prepareStatement(sqlItem)) {
                    for (ItemPedido item : pedido.getItens()) {
                        stmtItem.setInt(1, pedidoId);
                        stmtItem.setInt(2, item.getProdutoId());
                        stmtItem.setInt(3, item.getQuantidade());

                        if (item.getPreferencias() != null && !item.getPreferencias().isBlank()) {
                            stmtItem.setString(4, item.getPreferencias().trim());
                        } else {
                            stmtItem.setNull(4, Types.VARCHAR);
                        }

                        stmtItem.addBatch();
                    }
                    stmtItem.executeBatch();
                }

                conexao.commit();
                return pedidoId;
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar pedido: " + e.getMessage(), e);
        }
    }

    public List<PedidoResumoDTO> buscarPedidosPorCliente(int clienteId) {
        String sql = """
                SELECT p.id_pedido,
                       p.data_pedido,
                       p.data_entrega,
                       p.status_pedido,
                       COALESCE(pg.status_pagamento, 'PENDENTE') AS status_pagamento
                FROM pedido p
                LEFT JOIN pagamento pg ON pg.pedido_id = p.id_pedido
                WHERE p.cliente_id = ?
                ORDER BY p.id_pedido DESC
            """;

        List<PedidoResumoDTO> pedidos = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, clienteId);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Date dataEntrega = rs.getDate("data_entrega");
                    pedidos.add(new PedidoResumoDTO(
                            rs.getInt("id_pedido"),
                            rs.getDate("data_pedido").toString(),
                            dataEntrega != null ? dataEntrega.toString() : null,
                            rs.getString("status_pedido"),
                            rs.getString("status_pagamento")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pedidos do cliente: " + e.getMessage(), e);
        }
        return pedidos;
    }

    public List<PedidoResumoDTO> buscarPedidosPendentes() {
        String sql = """
                SELECT p.id_pedido,
                       p.data_pedido,
                       p.data_entrega,
                       p.status_pedido,
                       COALESCE(pg.status_pagamento, 'PENDENTE') AS status_pagamento
                FROM pedido p
                LEFT JOIN pagamento pg ON pg.pedido_id = p.id_pedido
                WHERE p.status_pedido = 'PENDENTE'
                ORDER BY p.data_entrega ASC NULLS LAST, p.id_pedido ASC
            """;
        return buscarPedidosPorConsulta(sql, "Erro ao buscar pedidos pendentes");
    }

    public List<PedidoResumoDTO> buscarPedidosAprovados() {
        String sql = """
                SELECT p.id_pedido,
                       p.data_pedido,
                       p.data_entrega,
                       p.status_pedido,
                       COALESCE(pg.status_pagamento, 'PENDENTE') AS status_pagamento
                FROM pedido p
                LEFT JOIN pagamento pg ON pg.pedido_id = p.id_pedido
                WHERE p.status_pedido <> 'PENDENTE'
                ORDER BY p.data_entrega ASC NULLS LAST, p.id_pedido DESC
            """;
        return buscarPedidosPorConsulta(sql, "Erro ao buscar pedidos aprovados");
    }

    private List<PedidoResumoDTO> buscarPedidosPorConsulta(String sql, String mensagemErro) {
        List<PedidoResumoDTO> pedidos = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Date dataPedido = rs.getDate("data_pedido");
                Date dataEntrega = rs.getDate("data_entrega");
                pedidos.add(new PedidoResumoDTO(
                        rs.getInt("id_pedido"),
                        dataPedido != null ? dataPedido.toString() : null,
                        dataEntrega != null ? dataEntrega.toString() : null,
                        rs.getString("status_pedido"),
                        rs.getString("status_pagamento")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(mensagemErro + ": " + e.getMessage(), e);
        }
        return pedidos;
    }

    public void atualizarStatus(int pedidoId, StatusPedido statusPedido, Integer funcionarioId) {
        String sql = """
                UPDATE pedido
                SET status_pedido = ?, funcionario_id = ?
                WHERE id_pedido = ?
            """;

        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                statement.setString(1, statusPedido.name());
                if (funcionarioId != null) {
                    statement.setInt(2, funcionarioId);
                } else {
                    statement.setNull(2, Types.INTEGER);
                }
                statement.setInt(3, pedidoId);

                int linhas = statement.executeUpdate();
                if (linhas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Pedido não encontrado.");
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status do pedido: " + e.getMessage(), e);
        }
    }
}
