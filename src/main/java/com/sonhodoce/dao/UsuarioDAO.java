package com.sonhodoce.dao;

import com.sonhodoce.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioDAO implements IDAO<Usuario, Long> {
    @Override
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)";
    }
}
