package com.sonhodoce.dto;

public record EnderecoDTO(
    String logradouro,
    String numeroCasa,
    String bairro,
    String cidade,
    String estado
) {
}
