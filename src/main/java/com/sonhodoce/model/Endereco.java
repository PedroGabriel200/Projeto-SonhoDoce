package com.sonhodoce.model;

public class Endereco {
    private int id;
    private String logradouro;
    private String numeroCasa;
    private String bairro;
    private String cidade;
    private String estado;

    public Endereco(String logradouro, String numeroCasa, String bairro, String cidade, String estado){
        this.logradouro = logradouro;
        this.numeroCasa = numeroCasa;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
    }
}
