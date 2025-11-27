package interfaces;

import java.util.List;

public interface Pessoa extends IPessoa {
    void salvar(IPessoa pessoa);
    void remover(Long id);
    void alterar(IPessoa pessoa);
    List<IPessoa> listarTodos();
    IPessoa buscarPorId(Long id);
    IPessoa buscarPorCpf(String cpf);
    IPessoa buscarPorEmail(String email);
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getCpf();
    void setCpf(String cpf);
    String getTelefone();
    void setTelefone(String telefone);
    String getEmail();
    void setEmail(String email);
    boolean isAtivo();
    void setAtivo(boolean ativo);
}
