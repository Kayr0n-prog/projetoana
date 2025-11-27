package repositorio;

import database.ConexaoDB;
import entities.Modalidade;
import interfaces.Repositorio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModalidadeRepositorio implements Repositorio<Modalidade> {
    
    @Override
    public void salvar(Modalidade modalidade) {
        String sql = "INSERT INTO modalidades (nome, descricao, ativo) VALUES (?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, modalidade.getNome());
            stmt.setString(2, modalidade.getDescricao());
            stmt.setBoolean(3, modalidade.isAtivo());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    modalidade.setId(rs.getLong(1));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar modalidade: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void atualizar(Modalidade modalidade) {
        String sql = "UPDATE modalidades SET nome = ?, descricao = ?, ativo = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, modalidade.getNome());
            stmt.setString(2, modalidade.getDescricao());
            stmt.setBoolean(3, modalidade.isAtivo());
            stmt.setLong(4, modalidade.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar modalidade: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM modalidades WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir modalidade: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public Modalidade buscarPorId(Long id) {
        String sql = "SELECT * FROM modalidades WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarModalidadeDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar modalidade por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<Modalidade> listarTodos() {
        List<Modalidade> modalidades = new ArrayList<>();
        String sql = "SELECT * FROM modalidades";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                modalidades.add(criarModalidadeDoResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar modalidades: " + e.getMessage());
            e.printStackTrace();
        }
        
        return modalidades;
    }
    
    // Métodos auxiliares
    private Modalidade criarModalidadeDoResultSet(ResultSet rs) throws SQLException {
        Modalidade m = new Modalidade();
        m.setId(rs.getLong("id"));
        m.setNome(rs.getString("nome"));
        m.setDescricao(rs.getString("descricao"));
        m.setAtivo(rs.getBoolean("ativo"));
        return m;
    }
    
    // Métodos específicos para Modalidade
    public Modalidade buscarPorNome(String nome) {
        String sql = "SELECT * FROM modalidades WHERE nome = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarModalidadeDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar modalidade por nome: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
} 