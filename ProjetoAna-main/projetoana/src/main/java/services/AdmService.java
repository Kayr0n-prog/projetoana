package services;

import interfaces.IAdm;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdmService {
    
    public IAdm salvar(IAdm adm) {
        String sql = "INSERT INTO administradores (nome, cpf, email, telefone, cargo, salario, login, senha) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, adm.getNome());
            stmt.setString(2, adm.getCpf());
            stmt.setString(3, adm.getEmail());
            stmt.setString(4, adm.getTelefone());
            stmt.setString(5, adm.getCargo());
            stmt.setDouble(6, adm.getSalario());
            stmt.setString(7, adm.getLogin());
            stmt.setString(8, adm.getSenha());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    adm.setId(rs.getLong(1));
                }
            }
            
            return adm;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void alterar(IAdm adm) {
        String sql = "UPDATE administradores SET nome = ?, cpf = ?, email = ?, telefone = ?, cargo = ?, salario = ?, login = ?, senha = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, adm.getNome());
            stmt.setString(2, adm.getCpf());
            stmt.setString(3, adm.getEmail());
            stmt.setString(4, adm.getTelefone());
            stmt.setString(5, adm.getCargo());
            stmt.setDouble(6, adm.getSalario());
            stmt.setString(7, adm.getLogin());
            stmt.setString(8, adm.getSenha());
            stmt.setLong(9, adm.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM administradores WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public IAdm buscarPorId(Long id) {
        String sql = "SELECT * FROM administradores WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAdmDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public IAdm buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM administradores WHERE cpf = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAdmDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<IAdm> listarTodos() {
        List<IAdm> administradores = new ArrayList<>();
        String sql = "SELECT * FROM administradores";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                administradores.add(criarAdmDoResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return administradores;
    }

    public List<IAdm> buscarPorNivelAcesso(int nivelAcesso) {
        List<IAdm> administradores = new ArrayList<>();
        String sql = "SELECT * FROM administradores WHERE nivel_acesso = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, nivelAcesso);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    administradores.add(criarAdmDoResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return administradores;
    }

    public IAdm buscarPorLogin(String login) {
        String sql = "SELECT * FROM administradores WHERE login = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, login);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarAdmDoResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<IAdm> buscarPorNome(String nome) {
        List<IAdm> administradores = new ArrayList<>();
        String sql = "SELECT * FROM administradores WHERE nome LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + nome + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    administradores.add(criarAdmDoResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return administradores;
    }

    private IAdm criarAdmDoResultSet(ResultSet rs) throws SQLException {
        IAdm adm = new entities.adm();
        adm.setId(rs.getLong("id"));
        adm.setNome(rs.getString("nome"));
        adm.setCpf(rs.getString("cpf"));
        adm.setEmail(rs.getString("email"));
        adm.setTelefone(rs.getString("telefone"));
        adm.setCargo(rs.getString("cargo"));
        adm.setSalario(rs.getDouble("salario"));
        adm.setLogin(rs.getString("login"));
        adm.setSenha(rs.getString("senha"));
        adm.setAtivo(rs.getBoolean("ativo"));
        return adm;
    }
} 