package com.sonhodoce.repository;

import com.sonhodoce.dao.PedidoDAO;
import com.sonhodoce.dto.PedidoResumoDTO;
import com.sonhodoce.model.Pedido;
import com.sonhodoce.model.StatusPedido;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PedidoRepository implements IRepository<Pedido, Integer> {

    private final PedidoDAO pedidoDAO;

    public PedidoRepository(PedidoDAO pedidoDAO) {
        this.pedidoDAO = pedidoDAO;
    }

    @Override
    public Pedido salvar(Pedido entidade) {
        pedidoDAO.salvar(entidade);
        return entidade;
    }

    @Override
    public Optional<Pedido> buscarPorId(Integer id) {
        return pedidoDAO.buscarPorId(id);
    }

    @Override
    public List<Pedido> listarTodos() {
        return pedidoDAO.listarTodos();
    }

    @Override
    public Pedido atualizar(Integer id, Pedido entidade) {
        pedidoDAO.atualizar(id, entidade);
        return entidade;
    }

    @Override
    public void deletar(Integer id) {
        pedidoDAO.deletar(id);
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
