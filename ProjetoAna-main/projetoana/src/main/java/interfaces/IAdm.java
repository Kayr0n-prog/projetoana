package interfaces;

import java.util.Date;

public interface IAdm {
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
    String getCargo();
    void setCargo(String cargo);
    double getSalario();
    void setSalario(double salario);
    int getNivelAcesso();
    void setNivelAcesso(int nivelAcesso);
    String getLogin();
    void setLogin(String login);
    String getSenha();
    void setSenha(String senha);
    Date getDataInicio();
    void setDataInicio(Date dataInicio);
    String getAcao();
    void setAcao(String acao);
    String getModalidadeAdm();
    void setModalidadeAdm(String modalidadeAdm);
    String getResponsavelAdm();
    void setResponsavelAdm(String responsavelAdm);
    boolean isAtivo();
    void setAtivo(boolean ativo);
} 