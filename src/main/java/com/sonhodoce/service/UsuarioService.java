//package com.sonhodoce.service;
//
//import com.sonhodoce.facade.Fachada;
//import com.sonhodoce.model.*;
//import com.sonhodoce.repository.UsuarioRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//@Service
//public class UsuarioService implements IService<Usuario, Long> {
//
//    private final UsuarioRepository usuarioRepository;
//    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//
//    public UsuarioService(UsuarioRepository usuarioRepository) {
//        this.usuarioRepository = usuarioRepository;
//    }
//
//    @Override
//    public Usuario salvar(Usuario usuario) {
//        validar(usuario);
//        return usuarioRepository.salvar(usuario);
//    }
//
//    @Override
//    public Optional<Usuario> buscarPorId(Long id) {
//        validarId(id);
//        return usuarioRepository.buscarPorId(id);
//    }
//
//    @Override
//    public List<Usuario> listarTodos() {
//        return usuarioRepository.listarTodos();
//    }
//
//    @Override
//    public Usuario atualizar(Long id, Usuario usuario) {
//        validarId(id);
//        validar(usuario);
//        return usuarioRepository.atualizar(id, usuario);
//    }
//
//    @Override
//    public void deletar(Long id) {
//        validarId(id);
//        usuarioRepository.deletar(id);
//    }
//
//    private void validar(Usuario usuario){
//        if(usuario == null){
//            throw new IllegalArgumentException("Não é permitido usuario nulo");
//        }
//        if(usuario.getNome() == null || usuario.getNome().isBlank()){
//            throw new IllegalArgumentException("Não é permitido nome vazio");
//        }
//        if(usuario.getCpf() == null || usuario.getCpf().isBlank()){
//            throw new IllegalArgumentException("Não é permitido cpf vazio");
//        }
//        if(usuario.getEmail() == null || usuario.getEmail().isBlank()){
//            throw new IllegalArgumentException("Não é permitido email vazio");
//        }
//        if(usuario.getSenhaHash() == null || usuario.getSenhaHash().isBlank()){
//            throw new IllegalArgumentException("Não é permitido senha vazia");
//        }
//        if(usuario.getDataNascimento() == null || usuario.getDataNascimento().isBlank()){
//            throw new IllegalArgumentException("Não é permitido data de nascimento vazia");
//        }
//    }
//
//    private void validarId(Long id) {
//        if (id == null || id <= 0) {
//            throw new IllegalArgumentException("O id informado é inválido");
//        }
//    }
//
//    public Usuario cadastrar(Usuario usuario, String senhaPura){
//        if(senhaPura == null || senhaPura.length() < 8){
//            throw new IllegalArgumentException("Não é permitido senha menor que 8 caracteres");
//        }
//        usuario.setSenhaHash(encoder.encode(senhaPura));
//        return salvar(usuario);
//    }
//
//    public Usuario cadastrar(Fachada.UsuarioCadastroDTO dto) {
//        Usuario usuario = converter(dto);
//        return cadastrar(usuario, dto.senha());  // o métod0 que já gera o hash
//    }
//
//    private Usuario converter(Fachada.UsuarioCadastroDTO dto){
//        if (dto == null || dto.tipo() == null) {
//            throw new IllegalArgumentException("O tipo do usuário é obrigatório");
//        }
//        Usuario usuario;
//        if (dto.tipo() == Fachada.TipoUsuario.CLIENTE) {
//            usuario = new Cliente(0, dto.nome(), dto.cpf(), dto.dataNascimento(),
//                    dto.email(), null, true, dto.fidelizado());
//        } else {
//            if (dto.cargo() == null || dto.cargo().isBlank()) {
//                throw new IllegalArgumentException("O cargo é obrigatório para funcionário");
//            }
//            if (dto.nivelAcesso() == null) {
//                throw new IllegalArgumentException("O nível de acesso é obrigatório para funcionário");
//            }
//            usuario = new Funcionario(0, dto.nome(), dto.cpf(), dto.dataNascimento(), dto.email(), null, true, dto.cargo(), dto.nivelAcesso());
//        }
//        if (dto.telefones() != null) {
//            for (Fachada.TelefoneDTO telefoneDTO : dto.telefones()) {
//                usuario.getTelefones().add(new Telefone(0, telefoneDTO.ddd(), telefoneDTO.numero(), telefoneDTO.tipo(), 0));
//            }
//        }
//        if (dto.enderecos() != null) {
//            for (Fachada.EnderecoDTO enderecoDTO : dto.enderecos()) {
//                usuario.getEnderecos().add(new Endereco(0, enderecoDTO.logradouro(), enderecoDTO.numeroCasa(), enderecoDTO.bairro(), enderecoDTO.cidade(), enderecoDTO.estado(), 0));
//            }
//        }
//        return usuario;
//    }
//
//    public Usuario login(String email, String senhaPura) {
//        if (email == null || email.isBlank() || senhaPura == null || senhaPura.isBlank()) {
//            throw new IllegalArgumentException("E-mail e senha são obrigatórios");
//        }
//
//        Usuario usuario = usuarioRepository.buscarPorEmail(email.trim())
//                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos"));
//
//        if (!encoder.matches(senhaPura, usuario.getSenhaHash())) {
//            throw new RuntimeException("E-mail ou senha inválidos");
//        }
//
//        if (!usuario.isAtivo()) {
//            throw new RuntimeException("Usuário inativo");
//        }
//
//        return usuario;
//    }
//
//}
