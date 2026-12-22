package com.sonhodoce.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexaoBD {

    // currentSchema: as tabelas ficam no schema sonho_doce_bd2, então não precisa prefixar no SQL.
    // stringtype=unspecified: deixa usar setString() em colunas date (ex.: dataNascimento).
    private static final String URL2 =
            "jdbc:postgresql://localhost:5432/sonhodoce?currentSchema=sonho_doce_bd2&stringtype=unspecified";
    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/sonhodoce?currentSchema=sonho_doce_bd2";
    private static final String USUARIO = "admdoce";
    private static final String SENHA = "admdoce";

    private ConexaoBD() {
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
