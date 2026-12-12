package com.sonhodoce.dao;

import com.sonhodoce.model.Telefone;

import java.sql.Connection;

public class TelefoneDAO implements IDAO<Telefone, Long> {
    private Connection conexao;

    public TelefoneDAO(Connection conexao){
        this.conexao = conexao;
    }
}
