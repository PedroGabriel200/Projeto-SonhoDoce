package com.sonhodoce.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private String dataNascimento; //atencao
    private String email;
    private String senhaHash;
    private boolean ativo;
    private List<Telefone> telefones;
    private List<Endereco> enderecos;

    public Usuario(int id, String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.senhaHash = senhaHash;
        this.ativo = ativo;
        this.telefones = new ArrayList<>();
        this.enderecos = new ArrayList<>();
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public List<Endereco> getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(List<Endereco> enderecos) {
        this.enderecos = enderecos;
    }

    protected boolean verificarSenha(String hashSenhaFornecido){
        if(hashSenhaFornecido.equals(this.senhaHash)){
            return true;
        } else {
            return false;
        }
    }
}
