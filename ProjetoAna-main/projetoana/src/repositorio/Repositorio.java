package repositorio;

import java.util.List;

public interface Repositorio<T> {
    void salvar(T objeto);
    void atualizar(T objeto);
    void excluir(Long id);
    T buscarPorId(Long id);
    List<T> listarTodos();
} 