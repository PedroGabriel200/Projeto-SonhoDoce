package com.sonhodoce.repository;

import com.sonhodoce.dao.PedidoDAO;
import com.sonhodoce.dto.PedidoResumoDTO;
import com.sonhodoce.model.Pedido;
import com.sonhodoce.model.StatusPedido;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PedidoRepository {

    private final PedidoDAO pedidoDAO;

    public PedidoRepository(PedidoDAO pedidoDAO) {
        this.pedidoDAO = pedidoDAO;
    }

    public int cadastrar(Pedido pedido) {
        return pedidoDAO.cadastrarPedido(pedido);
    }

    public List<PedidoResumoDTO> buscarPorCliente(int clienteId) {
        return pedidoDAO.buscarPedidosPorCliente(clienteId);
    }

    public List<PedidoResumoDTO> buscarPendentes() {
        return pedidoDAO.buscarPedidosPendentes();
    }

    public List<PedidoResumoDTO> buscarAprovados() {
        return pedidoDAO.buscarPedidosAprovados();
    }

    public void atualizarStatus(int pedidoId, StatusPedido statusPedido, Integer funcionarioId) {
        pedidoDAO.atualizarStatus(pedidoId, statusPedido, funcionarioId);
    }
}
