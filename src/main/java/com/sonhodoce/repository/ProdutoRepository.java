package com.sonhodoce.repository;

import com.sonhodoce.dao.ProdutoDAO;
import com.sonhodoce.model.Produto;
import com.sonhodoce.model.TipoProduto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProdutoRepository implements IRepository<Produto, Integer> {

    private final ProdutoDAO produtoDAO;

    public ProdutoRepository(ProdutoDAO produtoDAO) {
        this.produtoDAO = produtoDAO;
    }

    @Override
    public Produto salvar(Produto produto) {
        produtoDAO.salvar(produto);
        return produto;
    }

    @Override
    public Optional<Produto> buscarPorId(Integer id) {
        return produtoDAO.buscarPorId(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return produtoDAO.listarTodos();
    }

    @Override
    public Produto atualizar(Integer id, Produto produto) {
        produtoDAO.atualizar(id, produto);
        return produto;
    }

    @Override
    public void deletar(Integer id) {
        produtoDAO.deletar(id);
    }

    public List<Produto> listarAtivos() {
        return produtoDAO.listarAtivos();
    }

    public List<Produto> listarPorTipo(TipoProduto tipo) {
        return produtoDAO.listarPorTipo(tipo);
    }
}
