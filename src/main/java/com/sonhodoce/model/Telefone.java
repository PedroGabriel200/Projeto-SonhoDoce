package com.sonhodoce.model;

public class Telefone {
    private int id;
    private String ddd;
    private String numero;
    private String tipo;

    public Telefone(int id, String ddd, String numero, String tipo){
        this.id = id;
        this.ddd = ddd;
        this.numero = numero;
        this.tipo = tipo;
    }
}
