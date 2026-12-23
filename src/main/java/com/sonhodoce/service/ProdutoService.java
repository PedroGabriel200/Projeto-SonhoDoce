package com.sonhodoce.service;

import com.sonhodoce.dto.ProdutoDTO;
import com.sonhodoce.exception.ProdutoEmUsoException;
import com.sonhodoce.model.Produto;
import com.sonhodoce.model.TipoProduto;
import com.sonhodoce.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService implements IService<Produto, Integer> {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Override
    public Produto salvar(Produto produto) {
        validar(produto);
        return produtoRepository.salvar(produto);
    }

    @Override
    public Optional<Produto> buscarPorId(Integer id) {
        validarId(id);
        return produtoRepository.buscarPorId(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return produtoRepository.listarTodos();
    }

    @Override
    public Produto atualizar(Integer id, Produto produto) {
        validarId(id);
        validar(produto);
        if (produtoRepository.buscarPorId(id).isEmpty()) {
            throw new IllegalArgumentException("Produto não encontrado");
        }
        return produtoRepository.atualizar(id, produto);
    }

    @Override
    public void deletar(Integer id) {
        validarId(id);
        if (produtoRepository.buscarPorId(id).isEmpty()) {
            throw new IllegalArgumentException("Produto não encontrado");
        }
        produtoRepository.deletar(id);
    }

    public List<Produto> listarAtivos() {
        return produtoRepository.listarAtivos();
    }

    public List<Produto> listarPorTipo(TipoProduto tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do produto é obrigatório");
        }
        return produtoRepository.listarPorTipo(tipo);
    }

    public Produto desativar(Integer id) {
        validarId(id);
        Produto produto = produtoRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));
        produto.setAtivo(false);
        return produtoRepository.atualizar(id, produto);
    }

    public boolean remover(Integer id) {
        try {
            deletar(id);
            return true;
        } catch (ProdutoEmUsoException e) {
            desativar(id);
            return false;
        }
    }

    public Produto cadastrar(ProdutoDTO dto) {
        Produto produto = converter(dto);
        produto.setAtivo(true);
        return salvar(produto);
    }

    public Produto atualizar(Integer id, ProdutoDTO dto) {
        return atualizar(id, converter(dto));
    }

    private Produto converter(ProdutoDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Não é permitido produto nulo");
        }
        String tipo = dto.tipo() != null ? dto.tipo().name() : null;
        return new Produto(0, dto.nome(), tipo, dto.sabor(), dto.tamanho(), dto.categoria(),
                dto.valorUnitario(), dto.ativo());
    }

    private void validar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Não é permitido produto nulo");
        }
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("Não é permitido nome vazio");
        }
        if (produto.getNome().length() > 100) {
            throw new IllegalArgumentException("O nome pode ter no máximo 100 caracteres");
        }
        if (produto.getTipo() == null || produto.getTipo().isBlank()) {
            throw new IllegalArgumentException("O tipo do produto é obrigatório");
        }
        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do produto tem que ser maior que zero");
        }
    }

    private void validarId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("O id informado é inválido");
        }
    }
}
