package com.sonhodoce.dao;

import com.sonhodoce.model.Telefone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class TelefoneDAO implements IDAO<Telefone, Long> {
    private Connection conexao;

    public TelefoneDAO(Connection conexao){
        this.conexao = conexao;
    }

    @Override
    public void salvar(Telefone telefone){
        String sql = "INSERT INTO telefone (ddd, numero, tipo) VALUES (?,?,?)";

        try(PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, telefone.getDdd());
            statement.setString(2, telefone.getNumero());
            statement.setString(3, telefone.getTipo());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o telefone:" + e.getMessage());
        }
    }
}
