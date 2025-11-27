package services;

import interfaces.IModalidade;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModalidadeService {
    
    public IModalidade salvar(IModalidade modalidade) {
        String sql = "INSERT INTO modalidades (nome, descricao) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, modalidade.getNome());
            stmt.setString(2, modalidade.getDescricao());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    modalidade.setId(rs.getLong(1));
                }
            }
            
            return modalidade;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void alterar(IModalidade modalidade) {
        String sql = "UPDATE modalidades SET nome = ?, descricao = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, modalidade.getNome());
            stmt.setString(2, modalidade.getDescricao());
            stmt.setLong(3, modalidade.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM modalidades WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public IModalidade buscarPorId(Long id) {
        String sql = "SELECT * FROM modalidades WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarModalidadeDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public IModalidade buscarPorNome(String nome) {
        String sql = "SELECT * FROM modalidades WHERE nome = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarModalidadeDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<IModalidade> listarTodos() {
        List<IModalidade> modalidades = new ArrayList<>();
        String sql = "SELECT * FROM modalidades";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                modalidades.add(criarModalidadeDoResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return modalidades;
    }

    private IModalidade criarModalidadeDoResultSet(ResultSet rs) throws SQLException {
        IModalidade modalidade = new entities.Modalidade();
        modalidade.setId(rs.getLong("id"));
        modalidade.setNome(rs.getString("nome"));
        modalidade.setDescricao(rs.getString("descricao"));
        return modalidade;
    }
} 