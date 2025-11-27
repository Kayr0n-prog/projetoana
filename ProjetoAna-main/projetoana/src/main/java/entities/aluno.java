package entities;

import interfaces.IAluno;

public class aluno implements IAluno {
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private Long responsavelId;
    private String responsavel;
    private Long modalidadeId;
    private String modalidade;
    private int idade;
    private boolean ativo;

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

    public Long getResponsavelId() {
        return responsavelId;
    }

    public void setResponsavelId(Long responsavelId) {
        this.responsavelId = responsavelId;
    }

    @Override
    public String getResponsavel() {
        return responsavel;
    }

    @Override
    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public Long getModalidadeId() {
        return modalidadeId;
    }

    public void setModalidadeId(Long modalidadeId) {
        this.modalidadeId = modalidadeId;
    }

    @Override
    public String getModalidade() {
        return modalidade;
    }

    @Override
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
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
    public int getIdade() {
        return idade;
    }

    @Override
    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                ", responsavel='" + responsavel + '\'' +
                ", modalidade='" + modalidade + '\'' +
                ", idade=" + idade +
                ", ativo=" + ativo +
                '}';
    }
}
