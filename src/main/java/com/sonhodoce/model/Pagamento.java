package com.sonhodoce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pagamento {
    private int id;
    private String formaPagamento;
    private BigDecimal valorPago;
    private LocalDate dataPagamento;
    private StatusPagamento status;
    private int pedidoId;
    @JsonIgnore
    private Pedido pedido;

    public Pagamento() {

    }

    public Pagamento(int id, String formaPagamento, BigDecimal valorPago, LocalDate dataPagamento,
            StatusPagamento status, int pedidoId) {
        this.id = id;
        this.formaPagamento = formaPagamento;
        this.valorPago = valorPago;
        this.dataPagamento = dataPagamento;
        this.status = status;
        this.pedidoId = pedidoId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public StatusPagamento getStatus() {
        return status;
    }

    public void setStatus(StatusPagamento status) {
        this.status = status;
    }

    public int getPedidoId() {
        return pedido != null ? pedido.getId() : pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    @JsonIgnore
    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
        if (pedido != null) {
            this.pedidoId = pedido.getId();
        }
    }
}
