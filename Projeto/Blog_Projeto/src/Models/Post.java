package Models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class Post {

    private int idPost;
    private String titulo;
    private String conteudo;
    private LocalDateTime dataPublicacao;
    private int idUsuarioFk;

    public Post(int idPost, String titulo, String conteudo, LocalDateTime dataPublicacao, int idUsuarioFk) {
        this.idPost = idPost;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataPublicacao = dataPublicacao;
        this.idUsuarioFk = idUsuarioFk;
    }

    public static boolean create(Connection conn, Post post) throws SQLException {
        String sql = "INSERT INTO Posts (id_post, titulo, conteudo, data_publicacao, Usuários_id_usuario) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, post.idPost);
            stmt.setString(2, post.titulo);
            stmt.setString(3, post.conteudo);
            stmt.setObject(4, post.dataPublicacao);
            stmt.setInt(5, post.idUsuarioFk);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static Post read(Connection conn, int idPost) throws SQLException {
        String sql = "SELECT * FROM Posts WHERE id_post = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPost);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Post(
                            rs.getInt("id_post"),
                            rs.getString("titulo"),
                            rs.getString("conteudo"),
                            rs.getTimestamp("data_publicacao").toLocalDateTime(),
                            rs.getInt("Usuários_id_usuario")
                    );
                }
            }
        }
        return null;
    }

    public static boolean update(Connection conn, Post post) throws SQLException {
        String sql = "UPDATE Posts SET titulo = ?, conteudo = ? WHERE id_post = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, post.titulo);
            stmt.setString(2, post.conteudo);
            stmt.setInt(3, post.idPost);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean delete(Connection conn, int idPost) throws SQLException {
        removeAllTagsFromPost(conn, idPost);

        String sql = "DELETE FROM Posts WHERE id_post = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPost);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean addTagToPost(Connection conn, int idPost, int idTag) throws SQLException {
        String sql = "INSERT INTO Posts_has_Tags (Posts_id_post, Tags_id_tag) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPost);
            stmt.setInt(2, idTag);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean removeAllTagsFromPost(Connection conn, int idPost) throws SQLException {
        String sql = "DELETE FROM Posts_has_Tags WHERE Posts_id_post = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPost);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public int getIdPost() { return idPost; }
    public int getIdUsuarioFk() { return idUsuarioFk; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
}
