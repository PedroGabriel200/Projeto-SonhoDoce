package com.sonhodoce.dao;

import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class ConnectionFactory {
    private final String URL = "jdbc:postgresql://127.0.0.1:5432/sonhodoce?currentSchema=sonho_doce_bd2";
    private final String USUARIO = "admdoce";
    private final String SENHA = "admdoce";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
