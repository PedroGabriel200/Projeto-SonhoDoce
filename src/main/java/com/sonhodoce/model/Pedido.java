package com.sonhodoce.model;

import java.math.BigDecimal;
import java.util.List;

public class Pedido {
    private int id;
    private String dataPedido;       // "yyyy-MM-dd"
    private String dataEntrega;      // "yyyy-MM-dd" (pode ser null)
    private StatusPedido statusPedido;
    private TipoEntrega tipoEntrega;
    private BigDecimal valorTotal;
    private BigDecimal desconto;
    private String observacao;
    private int clienteId;
    private Integer funcionarioId;   // Integer porque pode ser null
    private Integer enderecoId;      // Integer porque pode ser null (RETIRADA_LOCAL)
    private List<ItemPedido> itens;

    public Pedido(
            int id,
            String dataPedido,
            String dataEntrega,
            StatusPedido statusPedido,
            TipoEntrega tipoEntrega,
            BigDecimal valorTotal,
            BigDecimal desconto,
            String observacao,
            int clienteId,
            Integer funcionarioId,
            Integer enderecoId
    ) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.dataEntrega = dataEntrega;
        this.statusPedido = statusPedido;
        this.tipoEntrega = tipoEntrega;
        this.valorTotal = valorTotal;
        this.desconto = desconto;
        this.observacao = observacao;
        this.clienteId = clienteId;
        this.funcionarioId = funcionarioId;
        this.enderecoId = enderecoId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(String dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(String dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    public TipoEntrega getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(TipoEntrega tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(Integer funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public Integer getEnderecoId() {
        return enderecoId;
    }

    public void setEnderecoId(Integer enderecoId) {
        this.enderecoId = enderecoId;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }
}
