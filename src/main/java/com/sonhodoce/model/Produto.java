package com.sonhodoce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

public class Produto {
    private int id;
    private String nome;
    private String tipo;
    private String sabor;
    private String tamanho;
    private String categoria;
    private BigDecimal preco;
    private boolean ativo;

    public Produto() {
    }

    public Produto(int id, String nome, String tipo, String sabor, String tamanho, String categoria,
            BigDecimal preco, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.categoria = categoria;
        this.preco = preco;
        this.ativo = ativo;
    }

    @Deprecated
    public Produto(int id, String nome, TipoProduto tipo, String sabor, String tamanho, String categoria,
            BigDecimal valorUnitario, boolean ativo) {
        this(id, nome, tipo != null ? tipo.name() : null, sabor, tamanho, categoria, valorUnitario, ativo);
    }

    public void atualizarPreco(BigDecimal novoPreco) {
        if (novoPreco == null || novoPreco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço não pode ser nulo ou negativo.");
        }
        this.preco = novoPreco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Deprecated
    @JsonIgnore
    public TipoProduto getTipoEnum() {
        return (tipo != null && !tipo.isBlank()) ? TipoProduto.valueOf(tipo.trim().toUpperCase()) : null;
    }

    @Deprecated
    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo != null ? tipo.name() : null;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    @Deprecated
    public BigDecimal getValorUnitario() {
        return preco;
    }

    @Deprecated
    public void setValorUnitario(BigDecimal valorUnitario) {
        this.preco = valorUnitario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
