package services;

import interfaces.IAluno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoService {
    
    public IAluno salvar(IAluno aluno, String cpfResponsavel, String emailResponsavel, String telefoneResponsavel) {
        // Primeiro, vamos verificar se o responsável já existe pelo CPF
        Long responsavelId = buscarResponsavelPorCpf(cpfResponsavel);

        if (responsavelId == null) {
            // Responsável não encontrado, vamos salvar um novo
        String sqlResponsavel = "INSERT INTO responsaveis (nome, cpf, email, telefone) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlResponsavel, Statement.RETURN_GENERATED_KEYS)) {
            
                stmt.setString(1, aluno.getResponsavel()); // Usando o nome do aluno temporariamente
                stmt.setString(2, cpfResponsavel);
                stmt.setString(3, emailResponsavel);
                stmt.setString(4, telefoneResponsavel);
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    responsavelId = rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
                return null;
            }
        }

        // Buscar o ID da modalidade pelo nome
        Long modalidadeId = buscarModalidadePorNome(aluno.getModalidade());
        if (modalidadeId == null) {
            System.out.println("Erro: Modalidade '" + aluno.getModalidade() + "' não encontrada!");
            return null;
        }
        
        // Agora vamos salvar o aluno usando o responsavelId e modalidadeId
        String sql = "INSERT INTO alunos (nome, cpf, email, telefone, idade, responsavel_id, responsavel_nome, modalidade_id, modalidade_nome) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setInt(5, aluno.getIdade());
            stmt.setLong(6, responsavelId);
            stmt.setString(7, aluno.getResponsavel());
            stmt.setLong(8, modalidadeId);
            stmt.setString(9, aluno.getModalidade());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    aluno.setId(rs.getLong(1));
                }
            }
            
            return aluno;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void alterar(IAluno aluno) {
        // Primeiro, vamos atualizar o responsável
        String sqlResponsavel = "UPDATE responsaveis SET nome = ? WHERE id = (SELECT responsavel_id FROM alunos WHERE id = ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlResponsavel)) {
            
            stmt.setString(1, aluno.getResponsavel());
            stmt.setLong(2, aluno.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Buscar o ID da modalidade pelo nome
        Long modalidadeId = buscarModalidadePorNome(aluno.getModalidade());
        if (modalidadeId == null) {
            System.out.println("Erro: Modalidade '" + aluno.getModalidade() + "' não encontrada!");
            return;
        }
        
        // Agora vamos atualizar o aluno
        String sql = "UPDATE alunos SET nome = ?, cpf = ?, email = ?, telefone = ?, idade = ?, modalidade_id = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setInt(5, aluno.getIdade());
            stmt.setLong(6, modalidadeId);
            stmt.setLong(7, aluno.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM alunos WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public IAluno buscarPorId(Long id) {
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE a.id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAlunoDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public IAluno buscarPorCpf(String cpf) {
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id " +
                    "WHERE a.cpf = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAlunoDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<IAluno> listarTodos() {
        List<IAluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, m.nome as modalidade_nome, r.nome as responsavel_nome " +
                    "FROM alunos a " +
                    "LEFT JOIN modalidades m ON a.modalidade_id = m.id " +
                    "LEFT JOIN responsaveis r ON a.responsavel_id = r.id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                alunos.add(criarAlunoDoResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public List<IAluno> buscarPorModalidade(String modalidade) {
        List<IAluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, m.nome as modalidade_nome FROM alunos a " +
                    "JOIN modalidades m ON a.modalidade_id = m.id " +
                    "WHERE m.nome = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, modalidade);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(criarAlunoDoResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public List<IAluno> buscarPorResponsavel(String responsavel) {
        List<IAluno> alunos = new ArrayList<>();
        String sql = "SELECT a.* FROM alunos a JOIN responsaveis r ON a.responsavel_id = r.id WHERE r.nome = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, responsavel);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(criarAlunoDoResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    private IAluno criarAlunoDoResultSet(ResultSet rs) throws SQLException {
        IAluno aluno = new entities.aluno();
        aluno.setId(rs.getLong("id"));
        aluno.setNome(rs.getString("nome"));
        aluno.setCpf(rs.getString("cpf"));
        aluno.setEmail(rs.getString("email"));
        aluno.setTelefone(rs.getString("telefone"));
        aluno.setIdade(rs.getInt("idade"));
        
        // Buscar o nome da modalidade
        String modalidadeNome = rs.getString("modalidade_nome");
        if (modalidadeNome != null) {
            aluno.setModalidade(modalidadeNome);
        }
        
        // Buscar o nome do responsável
        String responsavelNome = rs.getString("responsavel_nome");
        if (responsavelNome != null) {
            aluno.setResponsavel(responsavelNome);
        }
        
        return aluno;
    }

    // Método auxiliar para buscar responsável por CPF
    private Long buscarResponsavelPorCpf(String cpf) {
        String sql = "SELECT id FROM responsaveis WHERE cpf = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Método auxiliar para buscar modalidade por nome
    private Long buscarModalidadePorNome(String nome) {
        String sql = "SELECT id FROM modalidades WHERE nome = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
} 