package interfaces;

import java.util.Date;
import java.util.List;

public interface Adm extends IAdm {
    // CRUD methods
    void salvar(IAdm adm);
    void remover(Long id);
    void alterar(IAdm adm);
    List<IAdm> listarTodos();
    IAdm buscarPorId(Long id);
    IAdm buscarPorLogin(String login);
    List<IAdm> buscarPorNome(String nome);
    
    // Getters and Setters
    Long getId();
    void setId(Long id);
    String getNome();
    void setNome(String nome);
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
