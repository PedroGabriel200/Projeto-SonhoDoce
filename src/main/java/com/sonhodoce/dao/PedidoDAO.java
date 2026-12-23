package com.sonhodoce.dao;

import com.sonhodoce.dto.PedidoResumoDTO;
import com.sonhodoce.model.*;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class PedidoDAO implements IDAO<Pedido, Integer> {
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
                    if (pedido.getDataEntrega() != null) {
                        stmtPedido.setDate(1, Date.valueOf(pedido.getDataEntrega()));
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

    @Override
    public void salvar(Pedido entidade) {
        int idGerado = cadastrarPedido(entidade);
        entidade.setId(idGerado);
    }

    @Override
    public Optional<Pedido> buscarPorId(int id) {
        String sql = """
                SELECT id_pedido, data_pedido, data_entrega, status_pedido, tipo_entrega,
                       valor_total, desconto, observacao, cliente_id, funcionario_id, endereco_id
                FROM pedido
                WHERE id_pedido = ?
                """;
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                Pedido pedido = montarPedido(rs);
                hidratarAssociacoes(conexao, pedido);
                pedido.setItens(buscarItensPorPedido(conexao, id));
                return Optional.of(pedido);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Pedido> listarTodos() {
        String sql = """
                SELECT id_pedido, data_pedido, data_entrega, status_pedido, tipo_entrega,
                       valor_total, desconto, observacao, cliente_id, funcionario_id, endereco_id
                FROM pedido
                ORDER BY id_pedido
                """;
        List<Pedido> pedidos = new ArrayList<>();
        try (Connection conexao = connectionFactory.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Pedido pedido = montarPedido(rs);
                hidratarAssociacoes(conexao, pedido);
                pedido.setItens(buscarItensPorPedido(conexao, pedido.getId()));
                pedidos.add(pedido);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pedidos: " + e.getMessage(), e);
        }
        return pedidos;
    }

    @Override
    public void atualizar(int id, Pedido entidade) {
        String sql = """
                UPDATE pedido
                SET data_entrega = ?, status_pedido = ?, tipo_entrega = ?, desconto = ?,
                    observacao = ?, cliente_id = ?, funcionario_id = ?, endereco_id = ?
                WHERE id_pedido = ?
                """;
        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement statement = conexao.prepareStatement(sql)) {
                if (entidade.getDataEntrega() != null) {
                    statement.setDate(1, Date.valueOf(entidade.getDataEntrega()));
                } else {
                    statement.setNull(1, Types.DATE);
                }
                statement.setString(2, entidade.getStatusPedido().name());
                statement.setString(3, entidade.getTipoEntrega().name());
                statement.setBigDecimal(4, entidade.getDesconto());
                if (entidade.getObservacao() != null && !entidade.getObservacao().isBlank()) {
                    statement.setString(5, entidade.getObservacao().trim());
                } else {
                    statement.setNull(5, Types.VARCHAR);
                }
                statement.setInt(6, entidade.getClienteId());
                if (entidade.getFuncionarioId() != null) {
                    statement.setInt(7, entidade.getFuncionarioId());
                } else {
                    statement.setNull(7, Types.INTEGER);
                }
                if (entidade.getEnderecoId() != null) {
                    statement.setInt(8, entidade.getEnderecoId());
                } else {
                    statement.setNull(8, Types.INTEGER);
                }
                statement.setInt(9, id);

                int linhas = statement.executeUpdate();
                if (linhas == 0) {
                    conexao.rollback();
                    throw new IllegalArgumentException("Pedido não encontrado.");
                }
                entidade.setId(id);
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public void deletar(int id) {
        String sqlItens = "DELETE FROM pedido_produto WHERE pedido_id = ?";
        String sqlPedido = "DELETE FROM pedido WHERE id_pedido = ?";
        try (Connection conexao = connectionFactory.getConnection()) {
            conexao.setAutoCommit(false);
            try {
                try (PreparedStatement stmtItens = conexao.prepareStatement(sqlItens)) {
                    stmtItens.setInt(1, id);
                    stmtItens.executeUpdate();
                }
                try (PreparedStatement stmtPedido = conexao.prepareStatement(sqlPedido)) {
                    stmtPedido.setInt(1, id);
                    int linhas = stmtPedido.executeUpdate();
                    if (linhas == 0) {
                        conexao.rollback();
                        throw new IllegalArgumentException("Pedido não encontrado.");
                    }
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar pedido: " + e.getMessage(), e);
        }
    }

    private Pedido montarPedido(ResultSet rs) throws SQLException {
        Date dataPedido = rs.getDate("data_pedido");
        Date dataEntrega = rs.getDate("data_entrega");
        int funcId = rs.getInt("funcionario_id");
        Integer funcionarioId = rs.wasNull() ? null : funcId;
        int endId = rs.getInt("endereco_id");
        Integer enderecoId = rs.wasNull() ? null : endId;

        Pedido pedido = new Pedido(
                rs.getInt("id_pedido"),
                dataPedido != null ? dataPedido.toLocalDate() : null,
                dataEntrega != null ? dataEntrega.toLocalDate() : null,
                StatusPedido.valueOf(rs.getString("status_pedido")),
                TipoEntrega.valueOf(rs.getString("tipo_entrega")),
                rs.getBigDecimal("valor_total"),
                rs.getBigDecimal("desconto"),
                rs.getString("observacao"),
                null,
                null,
                null
        );
        pedido.setClienteId(rs.getInt("cliente_id"));
        pedido.setFuncionarioId(funcionarioId);
        pedido.setEnderecoId(enderecoId);
        return pedido;
    }

    private void hidratarAssociacoes(Connection conexao, Pedido pedido) throws SQLException {
        String sqlCliente = """
                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, c.fidelizado
                FROM usuario u
                JOIN cliente c ON c.usuario_id = u.id
                WHERE u.id = ?
                """;
        try (PreparedStatement stmt = conexao.prepareStatement(sqlCliente)) {
            stmt.setInt(1, pedido.getClienteId());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Date nasc = rs.getDate("dataNascimento");
                    pedido.setCliente(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            nasc != null ? nasc.toLocalDate() : null,
                            rs.getString("email"),
                            rs.getString("senhaHash"),
                            rs.getBoolean("ativo"),
                            rs.getBoolean("fidelizado")
                    ));
                }
            }
        }

        if (pedido.getFuncionarioId() != null) {
            String sqlFunc = """
                    SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, f.cargo, f.nivelAcesso
                    FROM usuario u
                    JOIN funcionario f ON f.usuario_id = u.id
                    WHERE u.id = ?
                    """;
            try (PreparedStatement stmt = conexao.prepareStatement(sqlFunc)) {
                stmt.setInt(1, pedido.getFuncionarioId());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        Date nasc = rs.getDate("dataNascimento");
                        pedido.setFuncionario(new Funcionario(
                                rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("cpf"),
                                nasc != null ? nasc.toLocalDate() : null,
                                rs.getString("email"),
                                rs.getString("senhaHash"),
                                rs.getBoolean("ativo"),
                                rs.getString("cargo"),
                                NivelAcesso.valueOf(rs.getString("nivelAcesso"))
                        ));
                    }
                }
            }
        }

        if (pedido.getEnderecoId() != null) {
            String sqlEnd = "SELECT id_endereco, logradouro, numerocasa, bairro, cidade, estado, usuario_id FROM endereco WHERE id_endereco = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(sqlEnd)) {
                stmt.setInt(1, pedido.getEnderecoId());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        pedido.setEndereco(new Endereco(
                                rs.getInt("id_endereco"),
                                rs.getString("logradouro"),
                                rs.getString("numerocasa"),
                                rs.getString("bairro"),
                                rs.getString("cidade"),
                                rs.getString("estado"),
                                rs.getInt("usuario_id")
                        ));
                    }
                }
            }
        }

        String sqlPag = "SELECT id_pagamento, forma_pagamento, valor_pago, data_pagamento, status_pagamento, pedido_id FROM pagamento WHERE pedido_id = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sqlPag)) {
            stmt.setInt(1, pedido.getId());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Date dataPag = rs.getDate("data_pagamento");
                    Pagamento pag = new Pagamento(
                            rs.getInt("id_pagamento"),
                            rs.getString("forma_pagamento"),
                            rs.getBigDecimal("valor_pago"),
                            dataPag != null ? dataPag.toLocalDate() : null,
                            StatusPagamento.valueOf(rs.getString("status_pagamento")),
                            rs.getInt("pedido_id")
                    );
                    pag.setPedido(pedido);
                    pedido.setPagamento(pag);
                }
            }
        }
    }

    private List<ItemPedido> buscarItensPorPedido(Connection conexao, int pedidoId) throws SQLException {
        String sql = """
                SELECT i.pedido_id, i.produto_id, i.quantidade, i.preco_na_compra, i.preferencias,
                       pr.nome_produto, pr.tipo_produto, pr.sabor, pr.tamanho, pr.categoria, pr.valor_unitario, pr.ativo
                FROM pedido_produto i
                JOIN produto pr ON pr.id_produto = i.produto_id
                WHERE i.pedido_id = ?
                """;
        List<ItemPedido> itens = new ArrayList<>();
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, pedidoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String tipo = rs.getString("tipo_produto");
                    Produto produto = new Produto(
                            rs.getInt("produto_id"),
                            rs.getString("nome_produto"),
                            tipo != null ? tipo.toUpperCase() : null,
                            rs.getString("sabor"),
                            rs.getString("tamanho"),
                            rs.getString("categoria"),
                            rs.getBigDecimal("valor_unitario"),
                            rs.getBoolean("ativo")
                    );
                    ItemPedido item = new ItemPedido(
                            produto,
                            rs.getInt("quantidade"),
                            rs.getBigDecimal("preco_na_compra"),
                            rs.getString("preferencias")
                    );
                    item.setPedidoId(rs.getInt("pedido_id"));
                    itens.add(item);
                }
            }
        }
        return itens;
    }
}
