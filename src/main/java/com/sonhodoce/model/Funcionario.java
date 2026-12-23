package com.sonhodoce.model;

import java.time.LocalDate;

public class Funcionario extends Usuario {
    private String cargo;
    private NivelAcesso nivelAcesso;

    public Funcionario(int id, String nome, String cpf, LocalDate dataNascimento, String email, String senhaHash, boolean ativo, String cargo, NivelAcesso nivelAcesso) {
        super(id, nome, cpf, dataNascimento, email, senhaHash, ativo);
        this.cargo = cargo;
        this.nivelAcesso = nivelAcesso;
    }

    @Deprecated
    public Funcionario(int id, String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo, String cargo, NivelAcesso nivelAcesso) {
        super(id, nome, cpf, dataNascimento, email, senhaHash, ativo);
        this.cargo = cargo;
        this.nivelAcesso = nivelAcesso;
    }

    public boolean isGerente(){
        if (this.nivelAcesso  == NivelAcesso.GERENTE){
            return true;
        } else {
            return false;
        }
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public NivelAcesso getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNivelAcesso(NivelAcesso nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }
}
