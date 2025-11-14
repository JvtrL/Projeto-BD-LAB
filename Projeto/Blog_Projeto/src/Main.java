import DataBase.ConnectionFactory;
import Models.Perfil;
import Models.Post;
import Models.Tag;
import Models.Usuario;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        try (Connection conn = ConnectionFactory.getConnection()) {

            conn.setAutoCommit(false);
            System.out.println("Conexão estabelecida. Iniciando transação...");

            try {
                System.out.println("\n--- CRIANDO DADOS ---");

                Usuario user = new Usuario(1, "ana_dev", "ana@blog.com", "senhaForte123", LocalDateTime.now());
                Usuario.create(conn, user);
                System.out.println("Usuário 'ana_dev' criado.");

                Perfil profile = new Perfil(10, "Ana Desenvolvedora", "Dev Java e SQL.", user.getIdUsuario());
                Perfil.create(conn, profile);
                System.out.println("Perfil de 'Ana Desenvolvedora' criado.");

                Tag tagJava = new Tag(1, "Java");
                Tag tagSql = new Tag(2, "SQL");
                Tag.create(conn, tagJava);
                Tag.create(conn, tagSql);
                System.out.println("Tags 'Java' e 'SQL' criadas.");

                Post post = new Post(100, "Meu primeiro Post", "Olá! Este é o conteúdo...", LocalDateTime.now(), user.getIdUsuario());
                Post.create(conn, post);
                System.out.println("Post 100 criado.");

                Post.addTagToPost(conn, post.getIdPost(), tagJava.getIdTag());
                Post.addTagToPost(conn, post.getIdPost(), tagSql.getIdTag());
                System.out.println("Tags associadas ao Post 100.");

                System.out.println("\n--- ATUALIZANDO DADOS ---");

                Post postDoBanco = Post.read(conn, 100);
                System.out.println("Post lido do banco: " + postDoBanco.getTitulo());

                postDoBanco.setTitulo("Meu Post sobre Java e SQL (Editado)");
                Post.update(conn, postDoBanco);
                System.out.println("Post 100 atualizado.");

                System.out.println("\n--- DELETANDO DADOS ---");

                Post.delete(conn, postDoBanco.getIdPost());
                System.out.println("Post 100 deletado.");

                Tag.delete(conn, tagJava.getIdTag());
                Tag.delete(conn, tagSql.getIdTag());
                System.out.println("Tags deletadas.");

                Perfil.delete(conn, profile.getIdUsuarios());
                System.out.println("Perfil 10 deletado.");

                Usuario.delete(conn, user.getIdUsuario());
                System.out.println("Usuário 1 deletado.");

                conn.commit();
                System.out.println("\nTransação concluída com sucesso (COMMIT)!");

            } catch (SQLException e) {
                System.err.println("Erro na transação. Desfazendo (ROLLBACK)...");
                conn.rollback();
                e.printStackTrace();
            }

        } catch (SQLException e) {
            System.err.println("Falha ao conectar ao banco de dados!");
            e.printStackTrace();
        }
    }
}