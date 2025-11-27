package repositorio;

import database.ConexaoDB;
import entities.aluno;
import interfaces.Repositorio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepositorio implements Repositorio<aluno> {
    
    @Override
    public void salvar(aluno aluno) {
        String sql = "INSERT INTO alunos (nome, cpf, email, telefone, idade, responsavel_id, responsavel_nome, modalidade_id, modalidade_nome, ativo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setInt(5, aluno.getIdade());
            stmt.setLong(6, aluno.getResponsavelId());
            stmt.setString(7, aluno.getResponsavel());
            stmt.setLong(8, aluno.getModalidadeId());
            stmt.setString(9, aluno.getModalidade());
            stmt.setBoolean(10, aluno.isAtivo());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    aluno.setId(rs.getLong(1));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar aluno: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void atualizar(aluno aluno) {
        String sql = "UPDATE alunos SET nome = ?, cpf = ?, email = ?, telefone = ?, idade = ?, responsavel_id = ?, responsavel_nome = ?, modalidade_id = ?, modalidade_nome = ?, ativo = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setInt(5, aluno.getIdade());
            stmt.setLong(6, aluno.getResponsavelId());
            stmt.setString(7, aluno.getResponsavel());
            stmt.setLong(8, aluno.getModalidadeId());
            stmt.setString(9, aluno.getModalidade());
            stmt.setBoolean(10, aluno.isAtivo());
            stmt.setLong(11, aluno.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void excluir(Long id) {
        String sql = "DELETE FROM alunos WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir aluno: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public aluno buscarPorId(Long id) {
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE a.id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAlunoDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar aluno por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<aluno> listarTodos() {
        List<aluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                alunos.add(criarAlunoDoResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos: " + e.getMessage());
            e.printStackTrace();
        }
        
        return alunos;
    }
    
    // Métodos auxiliares
    private aluno criarAlunoDoResultSet(ResultSet rs) throws SQLException {
        aluno a = new aluno();
        a.setId(rs.getLong("id"));
        a.setNome(rs.getString("nome"));
        a.setCpf(rs.getString("cpf"));
        a.setEmail(rs.getString("email"));
        a.setTelefone(rs.getString("telefone"));
        a.setResponsavel(rs.getString("responsavel_nome"));
        a.setModalidade(rs.getString("modalidade_nome"));
        a.setIdade(rs.getInt("idade"));
        a.setAtivo(rs.getBoolean("ativo"));
        try {
            a.setResponsavelId(rs.getLong("responsavel_id"));
        } catch (SQLException e) { /* ignore if column not found */ }
        try {
            a.setModalidadeId(rs.getLong("modalidade_id"));
        } catch (SQLException e) { /* ignore if column not found */ }
        return a;
    }
    
    // Métodos específicos para Aluno
    public aluno buscarPorCpf(String cpf) {
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE a.cpf = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAlunoDoResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar aluno por CPF: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    public List<aluno> buscarPorModalidade(String modalidade) {
        List<aluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE m.nome = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, modalidade);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(criarAlunoDoResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar alunos por modalidade: " + e.getMessage());
            e.printStackTrace();
        }
        
        return alunos;
    }
    
    public List<aluno> buscarPorResponsavel(String responsavel) {
        List<aluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE r.nome = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, responsavel);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(criarAlunoDoResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar alunos por responsável: " + e.getMessage());
            e.printStackTrace();
        }
        
        return alunos;
    }
} 