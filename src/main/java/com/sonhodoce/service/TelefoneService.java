package com.sonhodoce.service;

import com.sonhodoce.dto.EnderecoDTO;
import com.sonhodoce.dto.TelefoneDTO;
import com.sonhodoce.model.Endereco;
import com.sonhodoce.model.Telefone;
import com.sonhodoce.repository.TelefoneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelefoneService {
    private final TelefoneRepository telefoneRepository;

    public TelefoneService(TelefoneRepository telefoneRepository) {
        this.telefoneRepository = telefoneRepository;
    }

    public void cadastrar(int usuarioId, TelefoneDTO dto) {
        if (dto.ddd() == null || dto.ddd().isBlank()) {
            throw new IllegalArgumentException("O DDD é obrigatório");
        }
        if (dto.numero() == null || dto.numero().isBlank()) {
            throw new IllegalArgumentException("O número é obrigatório");
        }

        Telefone telefone = new Telefone(0, dto.ddd().trim(), dto.numero().trim(), dto.tipo(), usuarioId);
        telefoneRepository.cadastrar(usuarioId, telefone);
    }

    public List<Telefone> listarPorUsuario(int usuarioId) {
        return telefoneRepository.buscarPorId(usuarioId);
    }

    public void atualizar(int usuarioId, int telefoneId, TelefoneDTO dto) {
        if (dto.ddd() == null || dto.ddd().isBlank()) {
            throw new IllegalArgumentException("O DDD é obrigatório");
        }
        if (dto.numero() == null || dto.numero().isBlank()) {
            throw new IllegalArgumentException("O número é obrigatório");
        }

        Telefone telefone = new Telefone(
                telefoneId,
                dto.ddd().trim(),
                dto.numero().trim(),
                dto.tipo() != null ? dto.tipo().trim() : null,
                usuarioId
        );
        telefoneRepository.atualizar(usuarioId, telefoneId, telefone);
    }
}
