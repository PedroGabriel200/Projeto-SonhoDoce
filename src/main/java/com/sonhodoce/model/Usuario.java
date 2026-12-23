package com.sonhodoce.model;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Equivalente à classe abstrata Pessoa no Diagrama 1 (Modelo de Domínio).
 */
public abstract class Usuario {
    private static final BCryptPasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();

    private int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String senhaHash;
    private boolean ativo;
    private List<Telefone> telefones;
    private List<Endereco> enderecos;

    public Usuario(int id, String nome, String cpf, LocalDate dataNascimento, String email, String senhaHash, boolean ativo) {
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

    @Deprecated
    public Usuario(int id, String nome, String cpf, String dataNascimento, String email, String senhaHash, boolean ativo) {
        this(id, nome, cpf, parseData(dataNascimento), email, senhaHash, ativo);
    }

    private static LocalDate parseData(String data) {
        return (data != null && !data.isBlank()) ? LocalDate.parse(data.trim()) : null;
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

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Deprecated
    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = parseData(dataNascimento);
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

    public boolean verificarSenha(String senhaPlana) {
        if (senhaPlana == null || this.senhaHash == null) {
            return false;
        }
        return PASSWORD_ENCODER.matches(senhaPlana, this.senhaHash);
    }
}
