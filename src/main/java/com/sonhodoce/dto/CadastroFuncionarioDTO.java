package com.sonhodoce.dto;

import com.sonhodoce.model.NivelAcesso;

public record CadastroFuncionarioDTO(String nome, String cpf, String dataNascimento, String email, String senha, String cargo, NivelAcesso nivelAcesso) {
}
