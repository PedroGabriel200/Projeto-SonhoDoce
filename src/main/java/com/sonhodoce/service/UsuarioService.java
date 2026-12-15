package com.sonhodoce.service;

import com.sonhodoce.model.Usuario;
import com.sonhodoce.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        validarId(id);
        return usuarioRepository.buscarPorId(id);
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    @Override
    public Usuario atualizar(Long id, Usuario usuario) {
        validarId(id);
        validar(usuario);
        return usuarioRepository.atualizar(id, usuario);
    }

    @Override
    public void deletar(Long id) {
        validarId(id);
        usuarioRepository.deletar(id);
    }
}
