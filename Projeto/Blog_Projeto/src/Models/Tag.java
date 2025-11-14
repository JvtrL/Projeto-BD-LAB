package Models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Tag {

    private int idTag;
    private String nomeTag;

    public Tag(int idTag, String nomeTag) {
        this.idTag = idTag;
        this.nomeTag = nomeTag;
    }

    public static boolean create(Connection conn, Tag tag) throws SQLException {
        String sql = "INSERT INTO Tags (id_tag, nome_tag) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, tag.idTag);
            stmt.setString(2, tag.nomeTag);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean delete(Connection conn, int idTag) throws SQLException {
        String sql = "DELETE FROM Tags WHERE id_tag = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTag);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public int getIdTag() { return idTag; }
    public String getNomeTag() { return nomeTag; }
}
