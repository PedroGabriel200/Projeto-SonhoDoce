package com.sonhodoce.service;

import com.sonhodoce.dto.CadastroFuncionarioDTO;
import com.sonhodoce.dto.FuncionarioResumoDTO;
import com.sonhodoce.model.Funcionario;
import com.sonhodoce.repository.FuncionarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    private final FuncionarioRepository funcionarioRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public FuncionarioService(FuncionarioRepository funcionarioRepository){
        this.funcionarioRepository = funcionarioRepository;
    }

    public void cadastrar(CadastroFuncionarioDTO dto){
        String senhaHash = encoder.encode(dto.senha());
        Funcionario funcionario = new Funcionario(
                0,
                dto.nome(),
                dto.cpf(),
                dto.dataNascimento(),
                dto.email(),
                senhaHash,
                true,
                dto.cargo(),
                dto.nivelAcesso()
        );
        funcionarioRepository.cadastrar(funcionario);
    }

    public List<FuncionarioResumoDTO> listarAtivos() {
        return funcionarioRepository.listarAtivos();
    }

    public boolean remover(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Funcionário inválido.");
        }
        return funcionarioRepository.remover(id);
    }
}
