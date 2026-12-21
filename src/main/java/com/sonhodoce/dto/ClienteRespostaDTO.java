package com.sonhodoce.dto;

public record ClienteRespostaDTO(
        int id,
        String nome,
        String email,
        String cpf,
        String dataNascimento,
        boolean fidelizado) {
}
