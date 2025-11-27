package interfaces;

import java.util.List;

public interface Modalidade extends IModalidade {
    // CRUD methods
    void salvar(IModalidade modalidade);
    void remover(Long id);
    void alterar(IModalidade modalidade);
    List<IModalidade> listarTodos();
    IModalidade buscarPorId(Long id);
    IModalidade buscarPorNome(String nome);
    
    // Getters and Setters
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getDescricao();
    void setDescricao(String descricao);
    boolean isAtivo();
    void setAtivo(boolean ativo);
} 