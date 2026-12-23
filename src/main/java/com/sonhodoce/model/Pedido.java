package com.sonhodoce.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private LocalDate dataPedido;
    private LocalDate dataEntrega;
    private StatusPedido statusPedido;
    private TipoEntrega tipoEntrega;
    private BigDecimal valorTotal;
    private BigDecimal desconto;
    private String observacao;
    private Cliente cliente;
    private Funcionario funcionario;
    private Endereco endereco;
    private Pagamento pagamento;
    private int clienteId;
    private Integer funcionarioId;
    private Integer enderecoId;
    private List<ItemPedido> itens;

    public Pedido(
            int id,
            LocalDate dataPedido,
            LocalDate dataEntrega,
            StatusPedido statusPedido,
            TipoEntrega tipoEntrega,
            BigDecimal valorTotal,
            BigDecimal desconto,
            String observacao,
            Cliente cliente,
            Funcionario funcionario,
            Endereco endereco
    ) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.dataEntrega = dataEntrega;
        this.statusPedido = statusPedido;
        this.tipoEntrega = tipoEntrega;
        this.valorTotal = valorTotal;
        this.desconto = desconto;
        this.observacao = observacao;
        setCliente(cliente);
        setFuncionario(funcionario);
        setEndereco(endereco);
        this.itens = new ArrayList<>();
    }

    @Deprecated
    public Pedido(
            int id,
            String dataPedido,
            String dataEntrega,
            StatusPedido statusPedido,
            TipoEntrega tipoEntrega,
            BigDecimal valorTotal,
            BigDecimal desconto,
            String observacao,
            int clienteId,
            Integer funcionarioId,
            Integer enderecoId
    ) {
        this.id = id;
        this.dataPedido = parseData(dataPedido);
        this.dataEntrega = parseData(dataEntrega);
        this.statusPedido = statusPedido;
        this.tipoEntrega = tipoEntrega;
        this.valorTotal = valorTotal;
        this.desconto = desconto;
        this.observacao = observacao;
        this.clienteId = clienteId;
        this.funcionarioId = funcionarioId;
        this.enderecoId = enderecoId;
        this.itens = new ArrayList<>();
    }

    private static LocalDate parseData(String data) {
        return (data != null && !data.isBlank()) ? LocalDate.parse(data.trim()) : null;
    }

    public void adicionarItem(Produto produto, int qtd, String pref) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        }
        this.itens.add(new ItemPedido(produto, qtd, produto.getPreco(), pref));
    }

    public void removerItem(ItemPedido item) {
        if (this.itens != null) {
            this.itens.remove(item);
        }
    }

    public BigDecimal calcularValorTotal() {
        BigDecimal soma = BigDecimal.ZERO;
        if (this.itens != null) {
            for (ItemPedido item : this.itens) {
                if (item != null) {
                    soma = soma.add(item.calcularSubtotal());
                }
            }
        }
        BigDecimal desc = this.desconto != null ? this.desconto : BigDecimal.ZERO;
        BigDecimal total = soma.subtract(desc);
        return total.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : total;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    @Deprecated
    public void setDataPedido(String dataPedido) {
        this.dataPedido = parseData(dataPedido);
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    @Deprecated
    public void setDataEntrega(String dataEntrega) {
        this.dataEntrega = parseData(dataEntrega);
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    public TipoEntrega getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(TipoEntrega tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        if (cliente != null) {
            this.clienteId = cliente.getId();
        }
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        this.funcionarioId = funcionario != null ? funcionario.getId() : null;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
        this.enderecoId = endereco != null ? endereco.getId() : null;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public int getClienteId() {
        return cliente != null ? cliente.getId() : clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getFuncionarioId() {
        if (funcionario != null) {
            return funcionario.getId();
        }
        return funcionarioId;
    }

    public void setFuncionarioId(Integer funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public Integer getEnderecoId() {
        if (endereco != null) {
            return endereco.getId();
        }
        return enderecoId;
    }

    public void setEnderecoId(Integer enderecoId) {
        this.enderecoId = enderecoId;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }
}
