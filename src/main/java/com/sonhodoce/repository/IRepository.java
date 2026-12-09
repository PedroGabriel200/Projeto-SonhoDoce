package com.sonhodoce.repository;

import java.util.List;
import java.util.Optional;

public interface IRepository<T, ID> {

    T salvar(T entidade);

    Optional<T> buscarPorId(ID id);

    List<T> listarTodos();

    T atualizar(ID id, T entidade);

    void deletar(ID id);
}
