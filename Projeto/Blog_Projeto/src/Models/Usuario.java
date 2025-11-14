package Models;

import java.sql.*;
import java.time.LocalDateTime;

public class Usuario {

    private int idUsuario;
    private String nomeUsuario;
    private String emailUsuario;
    private String senha;
    private LocalDateTime dataDeCadastro;

    public Usuario(int idUsuario, String nomeUsuario, String emailUsuario, String senha, LocalDateTime dataDeCadastro) {
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
        this.emailUsuario = emailUsuario;
        this.senha = senha;
        this.dataDeCadastro = dataDeCadastro;
    }

    public static boolean create(Connection conn, Usuario usuario) throws SQLException {
        String sql = "INSERT INTO Usuários (id_usuario, nome_usuário, email_usuario, senha, data_de_cadastro) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuario.idUsuario);
            stmt.setString(2, usuario.nomeUsuario);
            stmt.setString(3, usuario.emailUsuario);
            stmt.setString(4, usuario.senha);
            stmt.setObject(5, usuario.dataDeCadastro);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static Usuario read(Connection conn, int idUsuario) throws SQLException {
        String sql = "SELECT * FROM Usuários WHERE id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("nome_usuário"),
                            rs.getString("email_usuario"),
                            rs.getString("senha"),
                            rs.getTimestamp("data_de_cadastro").toLocalDateTime()
                    );
                }
            }
        }
        return null;
    }

    public static boolean update(Connection conn, Usuario usuario) throws SQLException {
        String sql = "UPDATE Usuários SET nome_usuário = ?, email_usuario = ?, senha = ? WHERE id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.nomeUsuario);
            stmt.setString(2, usuario.emailUsuario);
            stmt.setString(3, usuario.senha);
            stmt.setInt(4, usuario.idUsuario);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean delete(Connection conn, int idUsuario) throws SQLException {
        String sql = "DELETE FROM Usuários WHERE id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public int getIdUsuario() { return idUsuario; }
    public String getNomeUsuario() { return nomeUsuario; }
    public String getEmailUsuario() { return emailUsuario; }
    public String getSenha() { return senha; }
    public LocalDateTime getDataDeCadastro() { return dataDeCadastro; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }
    public void setEmailUsuario(String emailUsuario) { this.emailUsuario = emailUsuario; }
    public void setSenha(String senha) { this.senha = senha; }
}