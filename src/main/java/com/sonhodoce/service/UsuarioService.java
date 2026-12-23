package com.sonhodoce.service;

import com.sonhodoce.model.Usuario;
import com.sonhodoce.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements IService<Usuario, Long> {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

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

    public Optional<Usuario> buscarPorEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail é obrigatório");
        }
        return usuarioRepository.buscarPorEmail(email.trim());
    }

    public Usuario cadastrar(Usuario usuario, String senhaPura) {
        if (senhaPura == null || senhaPura.length() < 8) {
            throw new IllegalArgumentException("Não é permitido senha menor que 8 caracteres");
        }
        usuario.setSenhaHash(encoder.encode(senhaPura));
        return salvar(usuario);
    }

    private void validar(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Não é permitido usuario nulo");
        }
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new IllegalArgumentException("Não é permitido nome vazio");
        }
        if (usuario.getCpf() == null || usuario.getCpf().isBlank()) {
            throw new IllegalArgumentException("Não é permitido cpf vazio");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("Não é permitido email vazio");
        }
        if (usuario.getSenhaHash() == null || usuario.getSenhaHash().isBlank()) {
            throw new IllegalArgumentException("Não é permitido senha vazia");
        }
        if (usuario.getDataNascimento() == null) {
            throw new IllegalArgumentException("Não é permitido data de nascimento vazia");
        }
    }

    private void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("O id informado é inválido");
        }
    }
}
