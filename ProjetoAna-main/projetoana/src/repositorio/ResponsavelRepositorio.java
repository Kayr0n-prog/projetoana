package repositorio;

import database.ConexaoDB;
import entities.Responsavel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResponsavelRepositorio implements Repositorio<Responsavel> {
    
    @Override
    public void salvar(Responsavel responsavel) {
        String sql = "INSERT INTO responsaveis (nome, cpf, email, telefone, ativo) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getCpf());
            stmt.setString(3, responsavel.getEmail());
            stmt.setString(4, responsavel.getTelefone());
            stmt.setBoolean(5, responsavel.isAtivo());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    responsavel.setId(rs.getLong(1));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar responsável: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void atualizar(Responsavel responsavel) {
        String sql = "UPDATE responsaveis SET nome = ?, cpf = ?, email = ?, telefone = ?, ativo = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getCpf());
            stmt.setString(3, responsavel.getEmail());
            stmt.setString(4, responsavel.getTelefone());
            stmt.setBoolean(5, responsavel.isAtivo());
            stmt.setLong(6, responsavel.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar responsável: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM responsaveis WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir responsável: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public Responsavel buscarPorId(Long id) {
        String sql = "SELECT * FROM responsaveis WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarResponsavelDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar responsável por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<Responsavel> listarTodos() {
        List<Responsavel> responsaveis = new ArrayList<>();
        String sql = "SELECT * FROM responsaveis";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                responsaveis.add(criarResponsavelDoResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar responsáveis: " + e.getMessage());
            e.printStackTrace();
        }
        
        return responsaveis;
    }
    
    // Métodos auxiliares
    private Responsavel criarResponsavelDoResultSet(ResultSet rs) throws SQLException {
        Responsavel r = new Responsavel();
        r.setId(rs.getLong("id"));
        r.setNome(rs.getString("nome"));
        r.setCpf(rs.getString("cpf"));
        r.setEmail(rs.getString("email"));
        r.setTelefone(rs.getString("telefone"));
        r.setAtivo(rs.getBoolean("ativo"));
        return r;
    }
    
    // Métodos específicos para Responsavel
    public Responsavel buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM responsaveis WHERE cpf = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarResponsavelDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar responsável por CPF: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
} 