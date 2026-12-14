package com.sonhodoce.repository;

import com.sonhodoce.dao.UsuarioDAO;
import com.sonhodoce.model.Usuario;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepository implements IRepository<Usuario, Long> {

    private final UsuarioDAO usuarioDAO;

    public UsuarioRepository(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        usuarioDAO.salvar(usuario);
        return usuario;
    }
}
