package services;

import interfaces.IResponsavel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResponsavelService {
    
    public IResponsavel salvar(IResponsavel responsavel) {
        String sql = "INSERT INTO responsaveis (nome, cpf, email, telefone) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getCpf());
            stmt.setString(3, responsavel.getEmail());
            stmt.setString(4, responsavel.getTelefone());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    responsavel.setId(rs.getLong(1));
                }
            }
            
            return responsavel;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void alterar(IResponsavel responsavel) {
        String sql = "UPDATE responsaveis SET nome = ?, cpf = ?, email = ?, telefone = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getCpf());
            stmt.setString(3, responsavel.getEmail());
            stmt.setString(4, responsavel.getTelefone());
            stmt.setLong(5, responsavel.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM responsaveis WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public IResponsavel buscarPorId(Long id) {
        String sql = "SELECT * FROM responsaveis WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarResponsavelDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public IResponsavel buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM responsaveis WHERE cpf = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarResponsavelDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<IResponsavel> listarTodos() {
        List<IResponsavel> responsaveis = new ArrayList<>();
        String sql = "SELECT * FROM responsaveis";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                responsaveis.add(criarResponsavelDoResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return responsaveis;
    }

    public List<IResponsavel> buscarPorNome(String nome) {
        List<IResponsavel> responsaveis = new ArrayList<>();
        String sql = "SELECT * FROM responsaveis WHERE nome LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + nome + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    responsaveis.add(criarResponsavelDoResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return responsaveis;
    }

    private IResponsavel criarResponsavelDoResultSet(ResultSet rs) throws SQLException {
        IResponsavel responsavel = new entities.Responsavel();
        responsavel.setId(rs.getLong("id"));
        responsavel.setNome(rs.getString("nome"));
        responsavel.setCpf(rs.getString("cpf"));
        responsavel.setEmail(rs.getString("email"));
        responsavel.setTelefone(rs.getString("telefone"));
        return responsavel;
    }
} 