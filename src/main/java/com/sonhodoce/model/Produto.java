package com.sonhodoce.model;

import java.math.BigDecimal;

public class Produto {
    private int id;
    private String nome;
    private TipoProduto tipo;
    private String sabor;
    private String tamanho;
    private String categoria;
    private BigDecimal valorUnitario;
    private boolean ativo;

    public Produto() {
    }

    public Produto(int id, String nome, TipoProduto tipo, String sabor, String tamanho, String categoria,
            BigDecimal valorUnitario, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.categoria = categoria;
        this.valorUnitario = valorUnitario;
        this.ativo = ativo;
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

    public TipoProduto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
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

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
