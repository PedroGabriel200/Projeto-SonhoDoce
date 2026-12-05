package com.sonhodoce.service;

import com.sonhodoce.model.Pagamento;
import com.sonhodoce.repository.PagamentoRepository;
import org.springframework.stereotype.Service;

@Service
public class PagamentoService implements IService<Pagamento, Long> {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }
}
