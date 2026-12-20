package com.sonhodoce.dao;

import com.sonhodoce.model.Cliente;

public class ClienteDAO{
    public void cadastrarCliente(Cliente cliente){
        String sql = """
                BEGIN;
                    WITH novo_usuario as (
                        INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)
                        RETURNING id
                    )
                    INSERT INTO cliente (id, fidelizado)
                    SELECT id, ? FROM novo_usuario;
                COMMIT;
                """;
    }
}
