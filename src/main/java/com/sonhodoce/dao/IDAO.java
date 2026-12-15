package com.sonhodoce.dao;

import java.util.List;
import java.util.Optional;

public interface IDAO<T, ID> {

    void salvar(T entidade);

    Optional<T> buscarPorId(int id);

    List<T> listarTodos();

    void atualizar(int id, T entidade);

    void deletar(int id);
}
