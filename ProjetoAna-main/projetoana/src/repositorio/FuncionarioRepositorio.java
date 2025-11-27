package repositorio;

import database.ConexaoDB;
import entities.funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioRepositorio implements Repositorio<funcionario> {
    
    @Override
    public void salvar(funcionario funcionario) {
        String sql = "INSERT INTO funcionarios (nome, cpf, email, telefone, cargo, salario, ativo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getEmail());
            stmt.setString(4, funcionario.getTelefone());
            stmt.setString(5, funcionario.getCargo());
            stmt.setDouble(6, funcionario.getSalario());
            stmt.setBoolean(7, funcionario.isAtivo());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    funcionario.setId(rs.getLong(1));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar funcionário: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void atualizar(funcionario funcionario) {
        String sql = "UPDATE funcionarios SET nome = ?, cpf = ?, email = ?, telefone = ?, cargo = ?, salario = ?, ativo = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getEmail());
            stmt.setString(4, funcionario.getTelefone());
            stmt.setString(5, funcionario.getCargo());
            stmt.setDouble(6, funcionario.getSalario());
            stmt.setBoolean(7, funcionario.isAtivo());
            stmt.setLong(8, funcionario.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar funcionário: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM funcionarios WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir funcionário: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public funcionario buscarPorId(Long id) {
        String sql = "SELECT * FROM funcionarios WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarFuncionarioDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionário por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<funcionario> listarTodos() {
        List<funcionario> funcionarios = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                funcionarios.add(criarFuncionarioDoResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar funcionários: " + e.getMessage());
            e.printStackTrace();
        }
        
        return funcionarios;
    }
    
    // Métodos auxiliares
    private funcionario criarFuncionarioDoResultSet(ResultSet rs) throws SQLException {
        funcionario f = new funcionario();
        f.setId(rs.getLong("id"));
        f.setNome(rs.getString("nome"));
        f.setCpf(rs.getString("cpf"));
        f.setEmail(rs.getString("email"));
        f.setTelefone(rs.getString("telefone"));
        f.setCargo(rs.getString("cargo"));
        f.setSalario(rs.getDouble("salario"));
        f.setAtivo(rs.getBoolean("ativo"));
        return f;
    }
    
    // Métodos específicos para Funcionario
    public funcionario buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM funcionarios WHERE cpf = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarFuncionarioDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionário por CPF: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    public List<funcionario> buscarPorCargo(String cargo) {
        List<funcionario> funcionarios = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios WHERE cargo = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cargo);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    funcionarios.add(criarFuncionarioDoResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionários por cargo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return funcionarios;
    }
} 