package interfaces;

import java.util.List;

public interface Funcionario extends IFuncionario {
    void salvar(IFuncionario funcionario);
    void remover(Long id);
    void alterar(IFuncionario funcionario);
    List<IFuncionario> listarTodos();
    IFuncionario buscarPorId(Long id);
    IFuncionario buscarPorCpf(String cpf);
    IFuncionario buscarPorCargo(String cargo);
}
