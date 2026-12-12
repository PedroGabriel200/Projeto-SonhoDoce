package com.sonhodoce.dao;

import com.sonhodoce.model.Usuario;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class UsuarioDAO implements IDAO<Usuario, Long> {
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)";

        try(PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, usuario.getNome());
            statement.setString(2, usuario.getCpf());
            statement.setString(3, usuario.getDataNascimento());
            statement.setString(4, usuario.getEmail());
            statement.setString(5, usuario.getSenhaHash());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o usuário:" + e.getMessage());
        }
    }
}
