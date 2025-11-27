package interfaces;

public interface IAluno {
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
    
    Long getResponsavelId();
    void setResponsavelId(Long id);
    String getResponsavel();
    void setResponsavel(String responsavel);
    
    Long getModalidadeId();
    void setModalidadeId(Long id);
    String getModalidade();
    void setModalidade(String modalidade);
    
    boolean isAtivo();
    void setAtivo(boolean ativo);
    
    int getIdade();
    void setIdade(int idade);
} 