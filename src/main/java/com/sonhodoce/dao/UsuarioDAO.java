package com.sonhodoce.dao;

import com.sonhodoce.model.Usuario;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class UsuarioDAO implements IDAO<Usuario, Long> {
    private Connection conexao;

    public UsuarioDAO(Connection conexao){
        this.conexao = conexao;
    }

    @Override
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)";

        try(PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o usuário:" + e.getMessage());
        }
    }
}
