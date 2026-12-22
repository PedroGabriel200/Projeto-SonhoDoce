package com.sonhodoce.dto;

import java.util.List;

public record CadastroPedidoDTO(
        int clienteId,
        String tipoEntrega,   // "RETIRADA_LOCAL" ou "DELIVERY"
        Integer enderecoId,   // null quando for RETIRADA_LOCAL
        String dataEntrega,   // "yyyy-MM-dd" (opcional)
        String observacao,
        List<ItemPedidoDTO> itens) {
}
