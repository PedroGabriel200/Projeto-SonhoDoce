package com.sonhodoce.service;

import com.sonhodoce.dto.AtualizarStatusPedidoDTO;
import com.sonhodoce.dto.CadastroPedidoDTO;
import com.sonhodoce.dto.ItemPedidoDTO;
import com.sonhodoce.dto.PedidoResumoDTO;
import com.sonhodoce.model.ItemPedido;
import com.sonhodoce.model.Pedido;
import com.sonhodoce.model.StatusPedido;
import com.sonhodoce.model.TipoEntrega;
import com.sonhodoce.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public int cadastrar(CadastroPedidoDTO dto) {
        if (dto.clienteId() <= 0) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (dto.itens() == null || dto.itens().isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter pelo menos um item.");
        }

        TipoEntrega tipoEntrega;
        try {
            String valor = dto.tipoEntrega() == null ? "RETIRADA_LOCAL" : dto.tipoEntrega().trim().toUpperCase();
            tipoEntrega = TipoEntrega.valueOf(valor);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de entrega inválido.");
        }

        Integer enderecoId = dto.enderecoId();
        if (tipoEntrega == TipoEntrega.DELIVERY && enderecoId == null) {
            throw new IllegalArgumentException("Selecione um endereço para delivery.");
        }
        if (tipoEntrega == TipoEntrega.RETIRADA_LOCAL) {
            enderecoId = null;
        }

        List<ItemPedido> itens = new ArrayList<>();
        for (ItemPedidoDTO itemDto : dto.itens()) {
            if (itemDto.quantidade() <= 0) {
                throw new IllegalArgumentException("A quantidade de cada item deve ser maior que zero.");
            }
            itens.add(new ItemPedido(
                    itemDto.produtoId(),
                    itemDto.quantidade(),
                    itemDto.preferencias()
            ));
        }

        Pedido pedido = new Pedido(
                0,
                null, // data_pedido vem do DEFAULT CURRENT_DATE no banco
                dto.dataEntrega(),
                StatusPedido.PENDENTE,
                tipoEntrega,
                BigDecimal.ZERO, // valor_total é calculado pela trigger
                BigDecimal.ZERO,
                dto.observacao(),
                dto.clienteId(),
                null,
                enderecoId
        );
        pedido.setItens(itens);

        return pedidoRepository.cadastrar(pedido);
    }

    public List<PedidoResumoDTO> listarPorCliente(int clienteId) {
        if (clienteId <= 0) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        return pedidoRepository.buscarPorCliente(clienteId);
    }

    public List<PedidoResumoDTO> listarPendentes() {
        return pedidoRepository.buscarPendentes();
    }

    public List<PedidoResumoDTO> listarAprovados() {
        return pedidoRepository.buscarAprovados();
    }

    public void atualizarStatus(int pedidoId, AtualizarStatusPedidoDTO dto) {
        if (pedidoId <= 0) {
            throw new IllegalArgumentException("Pedido inválido.");
        }
        if (dto.statusPedido() == null || dto.statusPedido().isBlank()) {
            throw new IllegalArgumentException("Status do pedido é obrigatório.");
        }

        StatusPedido novoStatus;
        try {
            novoStatus = StatusPedido.valueOf(dto.statusPedido().trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Status de pedido inválido.");
        }

        pedidoRepository.atualizarStatus(pedidoId, novoStatus, dto.funcionarioId());
    }
}
