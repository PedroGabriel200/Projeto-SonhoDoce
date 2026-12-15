package com.sonhodoce.service;

import com.sonhodoce.model.Usuario;
import com.sonhodoce.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements IService<Usuario, Long> {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        validar(usuario);
        return usuarioRepository.salvar(usuario);
    }
}
