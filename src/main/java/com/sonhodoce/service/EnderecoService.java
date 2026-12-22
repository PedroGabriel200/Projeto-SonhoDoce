package com.sonhodoce.service;

import com.sonhodoce.dto.EnderecoDTO;
import com.sonhodoce.model.Endereco;
import com.sonhodoce.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {
    private final EnderecoRepository enderecoRepository;

    public EnderecoService(EnderecoRepository enderecoRepository) {
        this.enderecoRepository = enderecoRepository;
    }

    public void atualizar(int usuarioId, int enderecoId, EnderecoDTO dto) {
        if (dto.logradouro() == null || dto.logradouro().isBlank()) {
            throw new IllegalArgumentException("O logradouro é obrigatório");
        }
        if (dto.numeroCasa() == null || dto.numeroCasa().isBlank()) {
            throw new IllegalArgumentException("O número da residência é obrigatório");
        }
        if (dto.bairro() == null || dto.bairro().isBlank()) {
            throw new IllegalArgumentException("O bairro é obrigatório");
        }
        if (dto.cidade() == null || dto.cidade().isBlank()) {
            throw new IllegalArgumentException("A cidade é obrigatória");
        }
        if (dto.estado() == null || dto.estado().trim().length() != 2) {
            throw new IllegalArgumentException("O estado deve ser a sigla com 2 letras (ex: PE)");
        }

        Endereco endereco = new Endereco(
                enderecoId,
                dto.logradouro().trim(),
                dto.numeroCasa().trim(),
                dto.bairro().trim(),
                dto.cidade().trim(),
                dto.estado().trim().toUpperCase(),
                usuarioId
        );
        enderecoRepository.atualizar(usuarioId, enderecoId, endereco);
    }

    public List<Endereco> listarPorUsuario(int usuarioId) {
        return enderecoRepository.buscarPorUsuario(usuarioId);
    }
}
