package com.sonhodoce.model;

public class Funcionario extends Usuario {
    private String cargo;
    private NivelAcesso nivelAcesso;

    public Funcionario(String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo, String cargo, NivelAcesso nivelAcesso){
        super(nome, cpf, dataNascimento, email, senhaHash, ativo);
        this.cargo = cargo;
        this.nivelAcesso = nivelAcesso;
    }
}
