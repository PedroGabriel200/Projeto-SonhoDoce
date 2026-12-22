package com.sonhodoce.exception;

public class ProdutoEmUsoException extends RuntimeException {
    public ProdutoEmUsoException() {
        super("O produto já está em pedidos e não pode ser apagado, desative ele");
    }
}
