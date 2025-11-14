package Models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Perfil {

    private int idUsuarios;
    private String nomeCompleto;
    private String biografia;
    private int idUsuarioFk;

    public Perfil(int idUsuarios, String nomeCompleto, String biografia, int idUsuarioFk) {
        this.idUsuarios = idUsuarios;
        this.nomeCompleto = nomeCompleto;
        this.biografia = biografia;
        this.idUsuarioFk = idUsuarioFk;
    }

    public static boolean create(Connection conn, Perfil perfil) throws SQLException {
        String sql = "INSERT INTO Perfils (id_usuarios, nome_completo, biografia, Usuários_id_usuario) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, perfil.idUsuarios);
            stmt.setString(2, perfil.nomeCompleto);
            stmt.setString(3, perfil.biografia);
            stmt.setInt(4, perfil.idUsuarioFk);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean delete(Connection conn, int idPerfil) throws SQLException {
        String sql = "DELETE FROM Perfils WHERE id_usuarios = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPerfil);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public int getIdUsuarios() { return idUsuarios; }
    public int getIdUsuarioFk() { return idUsuarioFk; }
}
