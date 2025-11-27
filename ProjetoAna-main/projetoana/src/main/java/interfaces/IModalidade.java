package interfaces;

public interface IModalidade {
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getDescricao();
    void setDescricao(String descricao);
    boolean isAtivo();
    void setAtivo(boolean ativo);
} 