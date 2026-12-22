package com.sonhodoce.service;

import com.sonhodoce.dto.CadastroPagamentoDTO;
import com.sonhodoce.model.Pagamento;
import com.sonhodoce.repository.PagamentoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import com.sonhodoce.model.StatusPagamento;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class PagamentoService implements IService<Pagamento, Long> {

    private final PagamentoRepository pagamentoRepository;
    private static final Set<String> FORMAS_VALIDAS = Set.of("pix", "especie", "credito", "debito");

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    //salvar pagamento
    @Override
    public Pagamento salvar(Pagamento entidade){
        if (entidade.getValorPago() == null || entidade.getValorPago().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor do pagamento inválido");
        }

        if(entidade.getFormaPagamento() == null || entidade.getFormaPagamento().isBlank()){
            throw new IllegalArgumentException("Forma de pagamento inválida");
        }

        entidade.setStatus(StatusPagamento.PENDENTE);

        return pagamentoRepository.salvar(entidade);
    }

    //confirmar pagmento
    public Pagamento confirmarPagamento(Long id){
        Pagamento pagamento = pagamentoRepository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Pagamento não encontrado"));

        if (pagamento.getStatus() != StatusPagamento.PENDENTE){
            throw new IllegalStateException("Só é possível confirmar pagamento pendente");
        }

        pagamento.setStatus(StatusPagamento.PAGO);
        pagamento.setDataPagamento(LocalDate.now());

        return pagamentoRepository.atualizar(id, pagamento);
    }

    //buscar id
    @Override
    public Optional<Pagamento> buscarPorId(Long id){
        return pagamentoRepository.buscarPorId(id);
    }

    //listar todos
    @Override
    public List<Pagamento> listarTodos() {
    return pagamentoRepository.listarTodos();
    }

    //atualizar
    @Override
    public Pagamento atualizar(Long id, Pagamento entidade){
        if(pagamentoRepository.buscarPorId(id).isEmpty()){
            throw new IllegalArgumentException("Pagamento não encontrado");
        }

        return pagamentoRepository.atualizar(id, entidade);
    }

    //deletar
    @Override
    public void deletar(Long id){
        Pagamento pagamento = pagamentoRepository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Pagamento não encontrado"));

        if (pagamento.getStatus() == StatusPagamento.PAGO){
            throw new IllegalStateException("Não é possível excluir o pagamento pago");
        }

        pagamentoRepository.deletar(id);
    }

    public void registrarPago(CadastroPagamentoDTO dto) {
        if (dto.pedidoId() <= 0) {
            throw new IllegalArgumentException("Pedido inválido.");
        }
        if (dto.formaPagamento() == null || dto.formaPagamento().isBlank()) {
            throw new IllegalArgumentException("Forma de pagamento obrigatória.");
        }

        String forma = dto.formaPagamento().trim().toLowerCase();
        if (!FORMAS_VALIDAS.contains(forma)) {
            throw new IllegalArgumentException("Forma de pagamento inválida: " + forma);
        }

        pagamentoRepository.registrarPagamentoPago(dto.pedidoId(), forma);
    }
}
