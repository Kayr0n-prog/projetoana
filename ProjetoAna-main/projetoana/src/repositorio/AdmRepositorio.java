package repositorio;

import database.ConexaoDB;
import entities.adm;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdmRepositorio implements Repositorio<adm> {
    
    @Override
    public void salvar(adm administrador) {
        String sql = "INSERT INTO administradores (nome, cpf, email, telefone, cargo, ativo) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, administrador.getNome());
            stmt.setString(2, administrador.getCpf());
            stmt.setString(3, administrador.getEmail());
            stmt.setString(4, administrador.getTelefone());
            stmt.setString(5, administrador.getCargo());
            stmt.setBoolean(6, administrador.isAtivo());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    administrador.setId(rs.getLong(1));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar administrador: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void atualizar(adm administrador) {
        String sql = "UPDATE administradores SET nome = ?, cpf = ?, email = ?, telefone = ?, cargo = ?, ativo = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, administrador.getNome());
            stmt.setString(2, administrador.getCpf());
            stmt.setString(3, administrador.getEmail());
            stmt.setString(4, administrador.getTelefone());
            stmt.setString(5, administrador.getCargo());
            stmt.setBoolean(6, administrador.isAtivo());
            stmt.setLong(7, administrador.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar administrador: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM administradores WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir administrador: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public adm buscarPorId(Long id) {
        String sql = "SELECT * FROM administradores WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAdmDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar administrador por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<adm> listarTodos() {
        List<adm> administradores = new ArrayList<>();
        String sql = "SELECT * FROM administradores";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                administradores.add(criarAdmDoResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar administradores: " + e.getMessage());
            e.printStackTrace();
        }
        
        return administradores;
    }
    
    // Métodos auxiliares
    private adm criarAdmDoResultSet(ResultSet rs) throws SQLException {
        adm a = new adm();
        a.setId(rs.getLong("id"));
        a.setNome(rs.getString("nome"));
        a.setCpf(rs.getString("cpf"));
        a.setEmail(rs.getString("email"));
        a.setTelefone(rs.getString("telefone"));
        a.setCargo(rs.getString("cargo"));
        a.setAtivo(rs.getBoolean("ativo"));
        return a;
    }
    
    // Métodos específicos para Adm
    public adm buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM administradores WHERE cpf = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAdmDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar administrador por CPF: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
} 