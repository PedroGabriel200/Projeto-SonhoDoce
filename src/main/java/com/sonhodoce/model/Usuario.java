package com.sonhodoce.model;

public abstract class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private String dataNascimento; //atencao
    private String email;
    private String senhaHash;
    private boolean ativo;

    public Usuario(String nome, String cpf, String dataNascimento, String email, String senhaHash){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.senhaHash = senhaHash;
    }
}
