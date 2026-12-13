package com.sonhodoce.dao;

import com.sonhodoce.model.*;
import org.springframework.stereotype.Component;

import java.sql.*;

@Component
public class UsuarioDAO implements IDAO<Usuario, Long> {
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuario (nome, cpf, dataNascimento, email, senhaHash, ativo) VALUES (?,?,?,?,?,?)";
        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, usuario.getNome());
            statement.setString(2, usuario.getCpf());
            statement.setString(3, usuario.getDataNascimento());
            statement.setString(4, usuario.getEmail());
            statement.setString(5, usuario.getSenhaHash());
            statement.executeUpdate();

            ResultSet resultSet = statement.getGeneratedKeys();

            if(resultSet.next()){
                String idGerado = resultSet.getString(1);
                TelefoneDAO telefoneDAO = new TelefoneDAO();
                for(Telefone telefone : usuario.getTelefones()){
                    telefoneDAO.salvar(telefone, idGerado);
                }

                EnderecoDAO enderecoDAO = new EnderecoDAO();
                for(Endereco endereco : usuario.getEnderecos()){
                    enderecoDAO.salvar(endereco, idGerado);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o usuário:" + e.getMessage());
        }
    }

    private static class TelefoneDAO implements IDAO<Telefone, Long>{

        private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
        private String usuario_db = "root";
        private String senha_db = "1234";

        @Override
        public void salvar(Telefone telefone){
            salvar(telefone, telefone.getId_usuario());
        }
        public void salvar(Telefone telefone, String usuario_id){
            String sql = "INSERT INTO telefone (ddd, numero, tipo, usuario_id) VALUES (?,?,?,?)";
            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                statement.setString(1, telefone.getDdd());
                statement.setString(2, telefone.getNumero());
                statement.setString(3, telefone.getTipo());
                statement.setString(4, usuario_id);
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Ocorreu um erro ao salvar o telefone:" + e.getMessage());
            }
        }
    }

    private static class EnderecoDAO implements IDAO<Endereco, Long>{
        private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
        private String usuario_db = "root";
        private String senha_db = "1234";

        @Override
        public void salvar(Endereco endereco){
            salvar(endereco, endereco.getUsuario_id());
        }
        public void salvar(Endereco endereco, String usuario_id){
            String sql = "INSERT INTO endereco (logradouro, numeroCasa, bairro, cidade, estado, usuario_id) VALUES (?,?,?,?,?,?)";
            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                statement.setString(1, endereco.getLogradouro());
                statement.setString(2, endereco.getNumeroCasa());
                statement.setString(3, endereco.getBairro());
                statement.setString(4, endereco.getCidade());
                statement.setString(5, endereco.getEstado());
                statement.setString(6, usuario_id);
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Ocorreu um erro ao salvar o endereco:" + e.getMessage());
            }
        }
    }

    private static class ClienteDAO implements IDAO<Cliente, Long>{
        private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
        private String usuario_db = "root";
        private String senha_db = "1234";

        @Override
        public void salvar(Cliente cliente){
            String sql = "INSERT INTO cliente (nome, cpf, dataNascimento, email, senhaHash, ativo, fidelizado) VALUES (?,?,?,?,?,?,?)";
            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                statement.setString(1, cliente.getNome());
                statement.setString(2, cliente.getCpf());
                statement.setString(3, cliente.getDataNascimento());
                statement.setString(4, cliente.getEmail());
                statement.setString(5, cliente.getSenhaHash());
                statement.setString(6, String.valueOf(cliente.isAtivo()));
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Ocorreu um erro ao salvar o cliente:" + e.getMessage());
            }
        }

    }

    private static class FuncionarioDAO implements IDAO<Funcionario, Long>{
        private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
        private String usuario_db = "root";
        private String senha_db = "1234";

        @Override
        public void salvar(Funcionario funcionario){
            String sql = "INSERT INTO funcionario (nome, cpf, dataNascimento, email, senhaHash, ativo, cargo, nivelAcesso) VALUES (?,?,?,?,?,?,?,?)";
            try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
                PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                statement.setString(1, funcionario.getNome());
                statement.setString(2, funcionario.getCpf());
                statement.setString(3, funcionario.getDataNascimento());
                statement.setString(4, funcionario.getEmail());
                statement.setString(5, funcionario.getSenhaHash());
                statement.setString(6, String.valueOf(funcionario.isAtivo()));
                statement.setString(7, funcionario.getCargo());
                statement.setString(8, String.valueOf(funcionario.getNivelAcesso()));
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Ocorreu um erro ao salvar o cliente:" + e.getMessage());
            }
        }
    }
}

public class TelefoneDAO implements IDAO<Telefone, Long>{
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Telefone telefone){
        salvar(telefone, telefone.getId_usuario());
    }
    public void salvar(Telefone telefone, String usuario_id){
        String sql = "INSERT INTO telefone (ddd, numero, tipo, usuario_id) VALUES (?,?,?,?)";
        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, telefone.getDdd());
            statement.setString(2, telefone.getNumero());
            statement.setString(3, telefone.getTipo());
            statement.setString(4, usuario_id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o telefone:" + e.getMessage());
        }
    }

}

public class EnderecoDAO implements IDAO<Endereco, Long>{
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Endereco endereco){
        salvar(endereco, endereco.getUsuario_id());
    }
    public void salvar(Endereco endereco, String usuario_id){
        String sql = "INSERT INTO endereco (logradouro, numeroCasa, bairro, cidade, estado, usuario_id) VALUES (?,?,?,?,?,?)";
        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, endereco.getLogradouro());
            statement.setString(2, endereco.getNumeroCasa());
            statement.setString(3, endereco.getBairro());
            statement.setString(4, endereco.getCidade());
            statement.setString(5, endereco.getEstado());
            statement.setString(6, usuario_id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o endereco:" + e.getMessage());
        }
    }

}

public class ClienteDAO implements IDAO<Cliente, Long>{
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Cliente cliente){
        String sql = "INSERT INTO cliente (nome, cpf, dataNascimento, email, senhaHash, ativo, fidelizado) VALUES (?,?,?,?,?,?,?)";
        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, cliente.getNome());
            statement.setString(2, cliente.getCpf());
            statement.setString(3, cliente.getDataNascimento());
            statement.setString(4, cliente.getEmail());
            statement.setString(5, cliente.getSenhaHash());
            statement.setString(6, String.valueOf(cliente.isAtivo()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o cliente:" + e.getMessage());
        }
    }

}

public class FuncionarioDAO implements IDAO<Funcionario, Long>{
    private String url = "jdbc:mysql://127.0.0.1:3306/?user=root";
    private String usuario_db = "root";
    private String senha_db = "1234";

    @Override
    public void salvar(Funcionario funcionario){
        String sql = "INSERT INTO funcionario (nome, cpf, dataNascimento, email, senhaHash, ativo, cargo, nivelAcesso) VALUES (?,?,?,?,?,?,?,?)";
        try(Connection conexao = DriverManager.getConnection(url, usuario_db, senha_db);
            PreparedStatement statement = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            statement.setString(1, funcionario.getNome());
            statement.setString(2, funcionario.getCpf());
            statement.setString(3, funcionario.getDataNascimento());
            statement.setString(4, funcionario.getEmail());
            statement.setString(5, funcionario.getSenhaHash());
            statement.setString(6, String.valueOf(funcionario.isAtivo()));
            statement.setString(7, funcionario.getCargo());
            statement.setString(8, String.valueOf(funcionario.getNivelAcesso()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um erro ao salvar o cliente:" + e.getMessage());
        }
    }

}
