package com.sonhodoce.dto;

import com.sonhodoce.model.TipoProduto;

import java.math.BigDecimal;

public record ProdutoDTO(
    String nome,
    TipoProduto tipo,
    String sabor,
    String tamanho,
    String categoria,
    BigDecimal valorUnitario,
    boolean ativo){}
