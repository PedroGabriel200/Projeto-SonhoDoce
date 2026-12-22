package com.sonhodoce.dto;

public record PedidoResumoDTO(
        int id,
        String dataPedido,
        String dataEntrega,
        String statusPedido,
        String statusPagamento
) {
}
