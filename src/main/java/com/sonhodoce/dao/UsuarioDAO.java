//package com.sonhodoce.dao;
//
//import com.sonhodoce.model.*;
//import org.springframework.stereotype.Component;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Component
//public class UsuarioDAO implements IDAO<Usuario, Long> {
//    protected static String url = "jdbc:postgresql://127.0.0.1:5432/sonhodoce";
//    protected static String usuario_db = "admdoce";
//    protected static String senha_db = "admdoce";
//
//    private final ClienteDAO clienteDAO = new ClienteDAO();
//    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
//    private final TelefoneDAO telefoneDAO = new TelefoneDAO();
//    private final EnderecoDAO enderecoDAO = new EnderecoDAO();
//
//    @Override
//    public void salvar(Usuario usuario){
//        String sql = "INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)";
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//            statement.setString(1, usuario.getNome());
//            statement.setString(2, usuario.getCpf());
//            statement.setString(3, usuario.getDataNascimento());
//            statement.setString(4, usuario.getEmail());
//            statement.setString(5, usuario.getSenhaHash());
//            statement.setBoolean(6, usuario.isAtivo());
//            statement.executeUpdate();
//
//            ResultSet resultSet = statement.getGeneratedKeys();
//
//            if(resultSet.next()){
//                int idGerado = resultSet.getInt(1);
//                usuario.setId(idGerado);
//
//                if(usuario instanceof Cliente){
//                    clienteDAO.salvar((Cliente) usuario);
//                } else if(usuario instanceof Funcionario){
//                    funcionarioDAO.salvar((Funcionario) usuario);
//                }
//
//                TelefoneDAO telefoneDAO = new TelefoneDAO();
//                for(Telefone telefone : usuario.getTelefones()){
//                    telefoneDAO.salvar(telefone, idGerado);
//                }
//
//                EnderecoDAO enderecoDAO = new EnderecoDAO();
//                for(Endereco endereco : usuario.getEnderecos()){
//                    enderecoDAO.salvar(endereco, idGerado);
//                }
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao salvar o usuário:" + e.getMessage());
//        }
//    }
//
//    @Override
//    public Optional<Usuario> buscarPorId(int id){
//        String sql = """
//                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo,
//                       c.usuario_id AS cliente_id, c.fidelizado,
//                       f.usuario_id AS funcionario_id, f.cargo, f.nivelAcesso
//                FROM usuario u
//                LEFT JOIN cliente c ON c.usuario_id = u.id
//                LEFT JOIN funcionario f ON f.usuario_id = u.id
//                WHERE u.id = ?
//                """;
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql)){
//            statement.setInt(1, id);
//            ResultSet resultSet = statement.executeQuery();
//
//            if(!resultSet.next()){
//                return Optional.empty();
//            }
//            Usuario usuario;
//            resultSet.getInt("cliente_id");
//            if(!resultSet.wasNull()){
//                usuario = new Cliente(resultSet.getInt("cliente_id"),resultSet.getString("nome"),resultSet.getString("cpf"),resultSet.getString("dataNascimento"),resultSet.getString("email"),resultSet.getString("senhaHash"),resultSet.getBoolean("ativo"),resultSet.getBoolean("fidelizado"));
//            } else {
//                resultSet.getInt("funcionario_id");
//                if(resultSet.wasNull()){
//                    throw new RuntimeException("O Usuário"+ id +" pesquisado não é Cliente nem Funcionário");
//                }
//                usuario = new Funcionario(resultSet.getInt("funcionario_id"),resultSet.getString("nome"),resultSet.getString("cpf"),resultSet.getString("dataNascimento"),resultSet.getString("email"),resultSet.getString("senhaHash"),resultSet.getBoolean("ativo"),resultSet.getString("cargo"),NivelAcesso.valueOf(resultSet.getString("NivelAcesso")));
//            }
//            usuario.setId(resultSet.getInt("id"));
//            usuario.setTelefones(telefoneDAO.listarPorUsuario(usuario.getId()));
//            usuario.setEnderecos(enderecoDAO.listarPorUsuario(usuario.getId()));
//            return Optional.of(usuario);
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao salvar o telefone:" + e.getMessage());
//        }
//    }
//
//    @Override
//    public List<Usuario> listarTodos(){
//        String sql = "SELECT id FROM usuario";
//        List<Usuario> usuarios = new ArrayList<>();
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql)){
//            ResultSet resultSet = statement.executeQuery();
//            while(resultSet.next()){
//                int id = resultSet.getInt("id");
//                Optional<Usuario> resultado = buscarPorId(id);
//
//                if (resultado.isPresent()) {
//                    Usuario usuario = resultado.get();
//                    usuarios.add(usuario);
//                }
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao buscar os usuarios:" + e.getMessage());
//        }
//        return usuarios;
//    }
//
//    @Override
//    public void atualizar(int id, Usuario usuario){
//        String sql = "UPDATE usuario SET nome = ?, cpf = ?, dataNascimento = ?, email = ?, senhaHash = ?, ativo = ? WHERE id = ?";
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//            statement.setString(1, usuario.getNome());
//            statement.setString(2, usuario.getCpf());
//            statement.setString(3, usuario.getDataNascimento());
//            statement.setString(4, usuario.getEmail());
//            statement.setString(5, usuario.getSenhaHash());
//            statement.setBoolean(6, usuario.isAtivo());
//            statement.setInt(7, id);
//            int linhasAfetadas = statement.executeUpdate();
//
//            if(linhasAfetadas == 0){
//                throw new RuntimeException("Não foi possivel encontrar e atualizar o usuário de id: "+id+" no banco de dados!");
//            }
//            usuario.setId(id);
//
//            if(usuario instanceof Cliente){
//                Cliente cliente = (Cliente)usuario;
//                clienteDAO.atualizar(cliente);
//            } else if (usuario instanceof Funcionario) {
//                Funcionario funcionario = (Funcionario)usuario;
//                funcionarioDAO.atualizar(funcionario);
//            }
//            telefoneDAO.deletarPorUsuario(id);
//            for(Telefone telefone : usuario.getTelefones()){
//                telefoneDAO.salvar(telefone,id);
//            }
//            enderecoDAO.deletarPorUsuario(id);
//            for(Endereco endereco : usuario.getEnderecos()){
//                enderecoDAO.salvar(endereco,id);
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao atualizar o usuário:" + e.getMessage());
//        }
//    }
//
//    @Override
//    public void deletar(int id){
//        telefoneDAO.deletarPorUsuario(id);
//        enderecoDAO.deletarPorUsuario(id);
//        clienteDAO.deletarPorUsuario(id);
//        funcionarioDAO.deletarPorUsuario(id);
//
//        String sql = "DELETE FROM usuario WHERE id = ?";
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql)){
//            statement.setInt(1,id);
//            int linhasAfetadas = statement.executeUpdate();
//            if(linhasAfetadas == 0){
//                throw new RuntimeException("Não foi possivel encontrar e deletar o usuário de id: "+id+" no banco de dados!");
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao apagar o usuario:" + e.getMessage());
//        }
//    }
//
//    public Optional<Usuario> buscarPorEmail(String email){
//        String sql = "SELECT id FROM usuario WHERE email = ?";
//        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//            PreparedStatement statement = conexao.prepareStatement(sql)){
//            statement.setString(1, email);
//            ResultSet resultSet = statement.executeQuery();
//
//            if(!resultSet.next()){
//                return Optional.empty();
//            }
//            return buscarPorId(resultSet.getInt("id"));
//        } catch (SQLException e) {
//            throw new RuntimeException("Ocorreu um erro ao buscar o usuário por e-mail:" + e.getMessage());
//        }
//    }
//
//    private static class TelefoneDAO implements IDAO<Telefone, Long>{
//
//        @Override
//        public void salvar(Telefone telefone){
//            salvar(telefone, telefone.getId_usuario());
//        }
//        public void salvar(Telefone telefone, int usuario_id){
//            String sql = "INSERT INTO telefone (ddd, numero, tipo, usuario_id) VALUES (?,?,?,?)";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//                statement.setString(1, telefone.getDdd());
//                statement.setString(2, telefone.getNumero());
//                statement.setString(3, telefone.getTipo());
//                statement.setInt(4, usuario_id);
//                statement.executeUpdate();
//
//                telefone.setId_usuario(usuario_id);
//                ResultSet resultSet = statement.getGeneratedKeys();
//                if(resultSet.next()){
//                    telefone.setId(resultSet.getInt(1));
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao salvar o telefone:" + e.getMessage());
//            }
//        }
//
//        public List<Telefone> listarPorUsuario(int usuario_id){
//            String sql = "SELECT id_telefone, ddd, numero, tipo, usuario_id FROM telefone WHERE usuario_id = ?";
//            List<Telefone> telefones = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    telefones.add(new Telefone(resultSet.getInt("id_telefone"),resultSet.getString("ddd"),resultSet.getString("numero"),resultSet.getString("tipo"),resultSet.getInt("usuario_id")));
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar os telefones:" + e.getMessage());
//            }
//            return telefones;
//        }
//
//        public void deletarPorUsuario(int usuario_id){
//            String sql = "DELETE FROM telefone WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao apagar os telefones:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public Optional<Telefone> buscarPorId(int id){
//            String sql = "SELECT id_telefone, ddd, numero, tipo, usuario_id FROM telefone WHERE id_telefone = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                ResultSet resultSet = statement.executeQuery();
//                if(!resultSet.next()){
//                    return Optional.empty();
//                }
//                Telefone telefone = new Telefone(resultSet.getInt("id_telefone"),resultSet.getString("ddd"),resultSet.getString("numero"),resultSet.getString("tipo"),resultSet.getInt("usuario_id"));
//                return Optional.of(telefone);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar o telefone:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public List<Telefone> listarTodos(){
//            String sql = "SELECT id_telefone, ddd, numero, tipo, usuario_id FROM telefone";
//            List<Telefone> telefones = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    Telefone telefone = new Telefone(resultSet.getInt("id_telefone"),resultSet.getString("ddd"),resultSet.getString("numero"),resultSet.getString("tipo"),resultSet.getInt("usuario_id"));
//                    telefones.add(telefone);
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao listar os telefones:" + e.getMessage());
//            }
//            return telefones;
//        }
//
//        @Override
//        public void atualizar(int id, Telefone telefone){
//            String sql = "UPDATE telefone SET ddd = ?, numero = ?, tipo = ? WHERE id_telefone = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setString(1,telefone.getDdd());
//                statement.setString(2, telefone.getNumero());
//                statement.setString(3, telefone.getTipo());
//                statement.setInt(4, id);
//                int linhasAfetadas = statement.executeUpdate();
//
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Telefone " + id + " não foi encontrado para atualizar");
//                }
//                telefone.setId(id);
//
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o telefone:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public void deletar(int id){
//            String sql = "DELETE FROM telefone WHERE id_telefone = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Telefone "+id+" não foi encontrado para deletar");
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao apagar o telefone:" + e.getMessage());
//            }
//        }
//    }
//
//    private static class EnderecoDAO implements IDAO<Endereco, Long>{
//
//        @Override
//        public void salvar(Endereco endereco){
//            salvar(endereco, endereco.getUsuario_id());
//        }
//        public void salvar(Endereco endereco, int usuario_id){
//            String sql = "INSERT INTO endereco (logradouro, numeroCasa, bairro, cidade, estado, usuario_id) VALUES (?,?,?,?,?,?)";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//                statement.setString(1, endereco.getLogradouro());
//                statement.setString(2, endereco.getNumeroCasa());
//                statement.setString(3, endereco.getBairro());
//                statement.setString(4, endereco.getCidade());
//                statement.setString(5, endereco.getEstado());
//                statement.setInt(6, usuario_id);
//                statement.executeUpdate();
//
//                endereco.setUsuario_id(usuario_id);
//                ResultSet resultSet = statement.getGeneratedKeys();
//                if(resultSet.next()){
//                    endereco.setId(resultSet.getInt(1));
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao salvar o endereco:" + e.getMessage());
//            }
//        }
//
//        public List<Endereco> listarPorUsuario(int usuario_id){
//            String sql = "SELECT id_endereco, logradouro, numeroCasa, bairro, cidade, estado, usuario_id FROM endereco WHERE usuario_id = ?";
//            List<Endereco> enderecos = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    enderecos.add(new Endereco(resultSet.getInt("id_endereco"),resultSet.getString("logradouro"),resultSet.getString("numeroCasa"),resultSet.getString("bairro"),resultSet.getString("cidade"),resultSet.getString("estado"),resultSet.getInt("usuario_id")));
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar os endereços:" + e.getMessage());
//            }
//            return enderecos;
//        }
//
//        public void deletarPorUsuario(int usuario_id){
//            String sql = "DELETE FROM endereco WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao apagar os endereços:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public Optional<Endereco> buscarPorId(int id){
//            String sql = "SELECT id_endereco, logradouro, numeroCasa, bairro, cidade, estado, usuario_id FROM endereco WHERE id_endereco = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                ResultSet resultSet = statement.executeQuery();
//                if(!resultSet.next()){
//                    return Optional.empty();
//                }
//                Endereco endereco = new Endereco(resultSet.getInt("id_endereco"),resultSet.getString("logradouro"),resultSet.getString("numeroCasa"),resultSet.getString("bairro"),resultSet.getString("cidade"),resultSet.getString("estado"),resultSet.getInt("usuario_id"));
//                return Optional.of(endereco);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar o endereço:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public List<Endereco> listarTodos(){
//            String sql = "SELECT id_endereco, logradouro, numeroCasa, bairro, cidade, estado, usuario_id FROM endereco";
//            List<Endereco> enderecos = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    enderecos.add(new Endereco(resultSet.getInt("id_endereco"),resultSet.getString("logradouro"),resultSet.getString("numeroCasa"),resultSet.getString("bairro"),resultSet.getString("cidade"),resultSet.getString("estado"),resultSet.getInt("usuario_id")));
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao listar os endereços:" + e.getMessage());
//            }
//            return enderecos;
//        }
//
//        @Override
//        public void atualizar(int id, Endereco endereco){
//            String sql = "UPDATE endereco SET logradouro = ?, numeroCasa = ?, bairro = ?, cidade = ?, estado = ? WHERE id_endereco = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setString(1, endereco.getLogradouro());
//                statement.setString(2, endereco.getNumeroCasa());
//                statement.setString(3, endereco.getBairro());
//                statement.setString(4, endereco.getCidade());
//                statement.setString(5, endereco.getEstado());
//                statement.setInt(6, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Endereço " + id + " não foi encontrado para atualizar");
//                }
//                endereco.setId(id);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o endereço:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public void deletar(int id){
//            String sql = "DELETE FROM endereco WHERE id_endereco = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                int linhasAfetadas = statement.executeUpdate();
//
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Endereço "+id+" não foi encontrado para deletar");
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao deletar o endereço:" + e.getMessage());
//            }
//        }
//    }
//
//    private static class ClienteDAO implements IDAO<Cliente, Long>{
//
//        @Override
//        public void salvar(Cliente cliente){
//            String sql = "INSERT INTO cliente (fidelizado, usuario_id) VALUES (?,?)";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//                statement.setBoolean(1, cliente.isFidelizado());
//                statement.setInt(2, cliente.getId());
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao salvar o cliente:" + e.getMessage());
//            }
//        }
//
//        public void atualizar(Cliente cliente){
//            String sql = "UPDATE cliente SET fidelizado = ? WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setBoolean(1, cliente.isFidelizado());
//                statement.setInt(2, cliente.getId());
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o cliente:" + e.getMessage());
//            }
//        }
//
//        public void deletarPorUsuario(int usuario_id){
//            String sql = "DELETE FROM cliente WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao apagar o cliente:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public Optional<Cliente> buscarPorId(int id){
//            String sql = """
//                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, c.fidelizado
//                FROM cliente c
//                INNER JOIN usuario u ON u.id = c.usuario_id
//                WHERE c.usuario_id = ?
//            """;
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                ResultSet resultSet = statement.executeQuery();
//                if(!resultSet.next()){
//                    return Optional.empty();
//                }
//                Cliente cliente = new Cliente(resultSet.getInt("id"), resultSet.getString("nome"),
//                        resultSet.getString("cpf"), resultSet.getString("dataNascimento"),
//                        resultSet.getString("email"), resultSet.getString("senhaHash"),
//                        resultSet.getBoolean("ativo"), resultSet.getBoolean("fidelizado"));
//
//                cliente.setTelefones(new TelefoneDAO().listarPorUsuario(cliente.getId()));
//                cliente.setEnderecos(new EnderecoDAO().listarPorUsuario(cliente.getId()));
//                return Optional.of(cliente);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar o cliente:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public List<Cliente> listarTodos(){
//            String sql = """
//                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, c.fidelizado
//                FROM cliente c
//                INNER JOIN usuario u ON u.id = c.usuario_id
//            """;
//            List<Cliente> clientes = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    Cliente cliente = new Cliente(resultSet.getInt("id"), resultSet.getString("nome"),
//                            resultSet.getString("cpf"), resultSet.getString("dataNascimento"),
//                            resultSet.getString("email"), resultSet.getString("senhaHash"),
//                            resultSet.getBoolean("ativo"), resultSet.getBoolean("fidelizado"));
//
//                    cliente.setTelefones(new TelefoneDAO().listarPorUsuario(cliente.getId()));
//                    cliente.setEnderecos(new EnderecoDAO().listarPorUsuario(cliente.getId()));
//                    clientes.add(cliente);
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao listar os clientes:" + e.getMessage());
//            }
//            return clientes;
//        }
//
//        @Override
//        public void atualizar(int id, Cliente cliente){
//            String sql = "UPDATE cliente SET fidelizado = ? WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setBoolean(1, cliente.isFidelizado());
//                statement.setInt(2, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Cliente "+id+" não foi encontrado para atualizar");
//                }
//                cliente.setId(id);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o cliente:" + e.getMessage());
//            }
//        }
//
//        public void deletar(int id){
//            String sql = "DELETE FROM cliente WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Cliente "+id+" não foi encontrado para deletar");
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao deletar o cliente:" + e.getMessage());
//            }
//        }
//    }
//
//    private static class FuncionarioDAO implements IDAO<Funcionario, Long>{
//
//        @Override
//        public void salvar(Funcionario funcionario){
//            String sql = "INSERT INTO funcionario (cargo, nivelAcesso, usuario_id) VALUES (?,?,?)";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
//                statement.setString(1, funcionario.getCargo());
//                statement.setString(2, String.valueOf(funcionario.getNivelAcesso()));
//                statement.setInt(3, funcionario.getId());
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao salvar o funcionario:" + e.getMessage());
//            }
//        }
//
//        public void atualizar(Funcionario funcionario){
//            String sql = "UPDATE funcionario SET cargo = ?, nivelAcesso = ? WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setString(1, funcionario.getCargo());
//                statement.setString(2, String.valueOf(funcionario.getNivelAcesso()));
//                statement.setInt(3, funcionario.getId());
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o funcionario:" + e.getMessage());
//            }
//        }
//
//        public void deletarPorUsuario(int usuario_id){
//            String sql = "DELETE FROM funcionario WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, usuario_id);
//                statement.executeUpdate();
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao apagar o funcionario:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public Optional<Funcionario> buscarPorId(int id){
//            String sql = """
//                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, f.cargo, f.nivelAcesso
//                FROM funcionario f
//                INNER JOIN usuario u ON u.id = f.usuario_id
//                WHERE f.usuario_id = ?
//            """;
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                ResultSet resultSet = statement.executeQuery();
//                if(!resultSet.next()){
//                    return Optional.empty();
//                }
//                Funcionario funcionario = new Funcionario(resultSet.getInt("id"), resultSet.getString("nome"),
//                        resultSet.getString("cpf"), resultSet.getString("dataNascimento"),
//                        resultSet.getString("email"), resultSet.getString("senhaHash"),
//                        resultSet.getBoolean("ativo"), resultSet.getString("cargo"),
//                        NivelAcesso.valueOf(resultSet.getString("nivelAcesso")));
//
//                funcionario.setTelefones(new TelefoneDAO().listarPorUsuario(funcionario.getId()));
//                funcionario.setEnderecos(new EnderecoDAO().listarPorUsuario(funcionario.getId()));
//                return Optional.of(funcionario);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao buscar o funcionário:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public List<Funcionario> listarTodos(){
//            String sql = """
//                SELECT u.id, u.nome, u.cpf, u.dataNascimento, u.email, u.senhaHash, u.ativo, f.cargo, f.nivelAcesso
//                FROM funcionario f
//                INNER JOIN usuario u ON u.id = f.usuario_id
//            """;
//            List<Funcionario> funcionarios = new ArrayList<>();
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                ResultSet resultSet = statement.executeQuery();
//                while(resultSet.next()){
//                    Funcionario funcionario = new Funcionario(resultSet.getInt("id"), resultSet.getString("nome"),
//                            resultSet.getString("cpf"), resultSet.getString("dataNascimento"),
//                            resultSet.getString("email"), resultSet.getString("senhaHash"),
//                            resultSet.getBoolean("ativo"), resultSet.getString("cargo"),
//                            NivelAcesso.valueOf(resultSet.getString("nivelAcesso")));
//
//                    funcionario.setTelefones(new TelefoneDAO().listarPorUsuario(funcionario.getId()));
//                    funcionario.setEnderecos(new EnderecoDAO().listarPorUsuario(funcionario.getId()));
//                    funcionarios.add(funcionario);
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao listar os funcionários:" + e.getMessage());
//            }
//            return funcionarios;
//        }
//
//        @Override
//        public void atualizar(int id, Funcionario funcionario){
//            String sql = "UPDATE funcionario SET cargo = ?, nivelAcesso = ? WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setString(1, funcionario.getCargo());
//                statement.setString(2, String.valueOf(funcionario.getNivelAcesso()));
//                statement.setInt(3, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Funcionário "+id+" não foi encontrado para atualizar");
//                }
//                funcionario.setId(id);
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao atualizar o funcionário:" + e.getMessage());
//            }
//        }
//
//        @Override
//        public void deletar(int id){
//            String sql = "DELETE FROM funcionario WHERE usuario_id = ?";
//            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
//                PreparedStatement statement = conexao.prepareStatement(sql)){
//                statement.setInt(1, id);
//                int linhasAfetadas = statement.executeUpdate();
//                if(linhasAfetadas == 0){
//                    throw new RuntimeException("O Funcionário "+id+" não foi encontrado para deletar");
//                }
//            } catch (SQLException e) {
//                throw new RuntimeException("Ocorreu um erro ao deletar o funcionário:" + e.getMessage());
//            }
//        }
//    }
//}
