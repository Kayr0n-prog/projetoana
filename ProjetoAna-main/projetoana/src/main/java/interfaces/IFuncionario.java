package interfaces;

public interface IFuncionario {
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
} 