//package com.sonhodoce.repository;
//
//import com.sonhodoce.dao.UsuarioDAO;
//import com.sonhodoce.model.Usuario;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class UsuarioRepository implements IRepository<Usuario, Long> {
//
//    private final UsuarioDAO usuarioDAO;
//
//    public UsuarioRepository(UsuarioDAO usuarioDAO) {
//        this.usuarioDAO = usuarioDAO;
//    }
//
//    @Override
//    public Usuario salvar(Usuario usuario) {
//        usuarioDAO.salvar(usuario);
//        return usuario;
//    }
//
//    @Override
//    public Optional<Usuario> buscarPorId(Long id) {
//        return usuarioDAO.buscarPorId(id.intValue());
//    }
//
//    @Override
//    public List<Usuario> listarTodos() {
//        return usuarioDAO.listarTodos();
//    }
//
//    @Override
//    public Usuario atualizar(Long id, Usuario usuario) {
//        usuarioDAO.atualizar(id.intValue(), usuario);
//        return usuario;
//    }
//
//    @Override
//    public void deletar(Long id) {
//        usuarioDAO.deletar(id.intValue());
//    }
//
//    public Optional<Usuario> buscarPorEmail(String email){
//        return usuarioDAO.buscarPorEmail(email);
//    }
//}
