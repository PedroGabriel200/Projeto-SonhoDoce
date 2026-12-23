package com.sonhodoce.model;

import java.time.LocalDate;

public class Cliente extends Usuario {
    private boolean fidelizado;

    public Cliente(int id, String nome, String cpf, LocalDate dataNascimento, String email, String senhaHash, boolean ativo, boolean fidelizado) {
        super(id, nome, cpf, dataNascimento, email, senhaHash, ativo);
        this.fidelizado = fidelizado;
    }

    @Deprecated
    public Cliente(int id, String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo, boolean fidelizado) {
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
