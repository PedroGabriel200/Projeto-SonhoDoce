package com.sonhodoce.repository;

import com.sonhodoce.dao.PagamentoDAO;
import com.sonhodoce.model.Pagamento;
import org.springframework.stereotype.Repository;

@Repository
public class PagamentoRepository implements IRepository<Pagamento, Long> {

    private final PagamentoDAO pagamentoDAO;

    public PagamentoRepository(PagamentoDAO pagamentoDAO) {
        this.pagamentoDAO = pagamentoDAO;
    }
}
