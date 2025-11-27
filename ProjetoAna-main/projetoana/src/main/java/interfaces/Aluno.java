package interfaces;

import java.util.List;

public interface Aluno {
    // CRUD methods
    void salvar(IAluno aluno);
    void remover(Long id);
    void alterar(IAluno aluno);
    List<IAluno> listarTodos();
    IAluno buscarPorId(Long id);
    IAluno buscarPorCpf(String cpf);
    IAluno buscarPorMatricula(String matricula);
    
    // Getters and Setters
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
    String getCpf();
    void setCpf(String cpf);
    String getMatricula();
    void setMatricula(String matricula);
    String getResponsavel();
    void setResponsavel(String responsavel);
    String getModalidade();
    void setModalidade(String modalidade);
    String getEndereco();
    void setEndereco(String endereco);
    boolean isAtivo();
    void setAtivo(boolean ativo);
}