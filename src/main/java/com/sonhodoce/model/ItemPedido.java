package com.sonhodoce.model;

import java.math.BigDecimal;

public class ItemPedido {
    private int pedidoId;
    private int produtoId;
    private Produto produto;
    private int quantidade;
    private BigDecimal precoUnitario;
    private String preferencias;

    public ItemPedido(Produto produto, int quantidade, BigDecimal precoUnitario, String preferencias) {
        this.produto = produto;
        this.produtoId = produto != null ? produto.getId() : 0;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.preferencias = preferencias;
    }

    @Deprecated
    public ItemPedido(int produtoId, int quantidade, String preferencias) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.preferencias = preferencias;
    }

    public BigDecimal calcularSubtotal() {
        if (precoUnitario == null) {
            return BigDecimal.ZERO;
        }
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        this.produtoId = produto != null ? produto.getId() : 0;
    }

    public int getProdutoId() {
        return produto != null ? produto.getId() : produtoId;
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

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Deprecated
    public BigDecimal getPrecoNaCompra() {
        return precoUnitario;
    }

    @Deprecated
    public void setPrecoNaCompra(BigDecimal precoNaCompra) {
        this.precoUnitario = precoNaCompra;
    }

    public String getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(String preferencias) {
        this.preferencias = preferencias;
    }
}
