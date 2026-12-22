package com.sonhodoce.model;

import java.math.BigDecimal;

public class ItemPedido {
    private int pedidoId;
    private int produtoId;
    private int quantidade;
    private BigDecimal precoNaCompra;
    private String preferencias;

    public ItemPedido(int produtoId, int quantidade, String preferencias) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.preferencias = preferencias;
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(int produtoId) {
        this.produtoId = produtoId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoNaCompra() {
        return precoNaCompra;
    }

    public void setPrecoNaCompra(BigDecimal precoNaCompra) {
        this.precoNaCompra = precoNaCompra;
    }

    public String getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(String preferencias) {
        this.preferencias = preferencias;
    }
}
