package com.sonhodoce.model;

public class Cliente extends Usuario {
    private boolean fidelizado;

    public Cliente(int id,String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo, boolean fidelizado){
        super(id, nome, cpf, dataNascimento, email, senhaHash, ativo);
        this.fidelizado = fidelizado;
    }

    public boolean isFidelizado() {
        return fidelizado;
    }

    public void setFidelizado(boolean fidelizado) {
        this.fidelizado = fidelizado;
    }
}
