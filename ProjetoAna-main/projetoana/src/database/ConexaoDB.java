package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL = "jdbc:mysql://localhost:3306/projetoana?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String SENHA = "root"; // Substitua pela senha que você definiu durante a instalação
    
    private static Connection conexao = null;
    
    public static Connection getConexao() {
        if (conexao == null) {
            try {
                // Registra o driver JDBC
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Tenta estabelecer a conexão
                System.out.println("Tentando conectar ao banco de dados...");
                System.out.println("URL: " + URL);
                System.out.println("Usuário: " + USUARIO);
                
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
            } catch (ClassNotFoundException e) {
                System.out.println("Erro: Driver JDBC não encontrado!");
                System.out.println("Verifique se o arquivo mysql-connector-java-8.0.33.jar está no classpath do projeto.");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("Erro ao conectar ao banco de dados!");
                System.out.println("Verifique se:");
                System.out.println("1. O MySQL está rodando");
                System.out.println("2. O banco de dados 'seu_banco' existe");
                System.out.println("3. O usuário e senha estão corretos");
                System.out.println("Mensagem de erro: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return conexao;
    }
    
    public static void fecharConexao() {
        if (conexao != null) {
            try {
                conexao.close();
                conexao = null;
                System.out.println("Conexão com o banco de dados fechada com sucesso!");
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão com o banco de dados: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    // Método para testar a conexão
    public static void testarConexao() {
        try {
            Connection conn = getConexao();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Teste de conexão bem-sucedido!");
                fecharConexao();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao testar conexão: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 