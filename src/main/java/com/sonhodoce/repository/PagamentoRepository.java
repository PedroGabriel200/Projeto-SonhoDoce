package com.sonhodoce.repository;

import com.sonhodoce.dao.PagamentoDAO;
import com.sonhodoce.model.Pagamento;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PagamentoRepository implements IRepository<Pagamento, Long> {

    private final PagamentoDAO pagamentoDAO;

    public PagamentoRepository(PagamentoDAO pagamentoDAO) {
        this.pagamentoDAO = pagamentoDAO;
    }

    // salvar
    @Override
    public Pagamento salvar(Pagamento entidade) {
        pagamentoDAO.salvar(entidade);
        return entidade;
    }

    // buscar id
    @Override
    public Optional<Pagamento> buscarPorId(Long id) {
        return pagamentoDAO.buscarPorId(id.intValue());
    }

    // listar todos
    @Override
    public List<Pagamento> listarTodos() {
        return pagamentoDAO.listarTodos();
    }

    // atualizar
    @Override
    public Pagamento atualizar(Long id, Pagamento entidade) {
        pagamentoDAO.atualizar(id.intValue(), entidade);
        return entidade;
    }

    // deletar
    @Override
    public void deletar(Long id) {
        pagamentoDAO.deletar(id.intValue());
    }

    public void registrarPagamentoPago(int pedidoId, String formaPagamento) {
        pagamentoDAO.registrarPagamentoPago(pedidoId, formaPagamento);
    }

}
