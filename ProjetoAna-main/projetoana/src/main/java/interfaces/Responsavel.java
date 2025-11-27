package interfaces;

import java.util.List;

public interface Responsavel {
    // CRUD methods
    void salvar(IResponsavel responsavel);
    void remover(Long id);
    void alterar(IResponsavel responsavel);
    List<IResponsavel> listarTodos();
    IResponsavel buscarPorId(Long id);
    IResponsavel buscarPorEmail(String email);
    
    // Getters and Setters
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getEmail();
    void setEmail(String email);
    String getTelefone();
    void setTelefone(String telefone);
    String getCargo();
    void setCargo(String cargo);
    boolean isAtivo();
    void setAtivo(boolean ativo);
} 