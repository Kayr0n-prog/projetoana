package interfaces;

public interface IResponsavel {
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getCpf();
    void setCpf(String cpf);
    String getEmail();
    void setEmail(String email);
    String getTelefone();
    void setTelefone(String telefone);
    boolean isAtivo();
    void setAtivo(boolean ativo);
} 