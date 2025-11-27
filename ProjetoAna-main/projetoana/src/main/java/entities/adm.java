package entities;

import interfaces.IAdm;
import java.util.Date;

public class adm implements IAdm {
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String cargo;
    private double salario;
    private int nivelAcesso;
    private String login;
    private String senha;
    private Date dataInicio;
    private String acao;
    private String modalidadeAdm;
    private String responsavelAdm;
    private boolean ativo;

    public adm() {
        this.ativo = true;
    }

    public adm(String nome, String cpf, String email, String telefone, String cargo, double salario, int nivelAcesso, String login, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.cargo = cargo;
        this.salario = salario;
        this.nivelAcesso = nivelAcesso;
        this.login = login;
        this.senha = senha;
        this.ativo = true;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String getCpf() {
        return cpf;
    }

    @Override
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getTelefone() {
        return telefone;
    }

    @Override
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String getCargo() {
        return cargo;
    }

    @Override
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public double getSalario() {
        return salario;
    }

    @Override
    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public int getNivelAcesso() {
        return nivelAcesso;
    }

    @Override
    public void setNivelAcesso(int nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String getLogin() {
        return login;
    }

    @Override
    public void setLogin(String login) {
        this.login = login;
    }

    @Override
    public String getSenha() {
        return senha;
    }

    @Override
    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public Date getDataInicio() {
        return dataInicio;
    }

    @Override
    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    @Override
    public String getAcao() {
        return acao;
    }

    @Override
    public void setAcao(String acao) {
        this.acao = acao;
    }

    @Override
    public String getModalidadeAdm() {
        return modalidadeAdm;
    }

    @Override
    public void setModalidadeAdm(String modalidadeAdm) {
        this.modalidadeAdm = modalidadeAdm;
    }

    @Override
    public String getResponsavelAdm() {
        return responsavelAdm;
    }

    @Override
    public void setResponsavelAdm(String responsavelAdm) {
        this.responsavelAdm = responsavelAdm;
    }

    @Override
    public String toString() {
        return "Administrador{" +
                "id=" + getId() +
                ", nome='" + getNome() + '\'' +
                ", cpf='" + getCpf() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", cargo='" + getCargo() + '\'' +
                ", salario=" + getSalario() +
                ", login='" + login + '\'' +
                ", ativo=" + isAtivo() +
                '}';
    }
}
