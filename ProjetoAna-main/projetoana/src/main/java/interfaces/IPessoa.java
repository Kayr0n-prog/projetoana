package interfaces;

public interface IPessoa {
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