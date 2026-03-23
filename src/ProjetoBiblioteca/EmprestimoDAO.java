package ProjetoBiblioteca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO {

    public void salvar(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimo (data_emprestimo, data_devolucao, id_livro, id_usuario) VALUES (?, ?, ?, ?)";

        try (Connection conn = new Conexao().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, emprestimo.getDataEmprestimo());
            stmt.setString(2, emprestimo.getDataDevolucao());
            stmt.setInt(3, emprestimo.getLivro().getIdLivro());
            stmt.setInt(4, emprestimo.getUsuario().getIdUsuario());

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar empréstimo: " + e.getMessage());
        }
    }

    public List<Emprestimo> listar() {
        List<Emprestimo> emprestimos = new ArrayList<>();

        String sql = "SELECT e.id_emprestimo, e.data_emprestimo, e.data_devolucao, " +
                     "l.id_livro, l.titulo, l.autor, l.ano_publicacao, l.disponivel, " +
                     "u.id_usuario, u.nome, u.cpf, u.telefone " +
                     "FROM emprestimo e " +
                     "INNER JOIN livro l ON e.id_livro = l.id_livro " +
                     "INNER JOIN usuario u ON e.id_usuario = u.id_usuario";

        try (Connection conn = new Conexao().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Livro livro = new Livro(
                        rs.getInt("id_livro"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao"),
                        rs.getBoolean("disponivel")
                );

                Usuario usuario = new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("telefone")
                );

                Emprestimo emprestimo = new Emprestimo(
                        rs.getInt("id_emprestimo"),
                        rs.getString("data_emprestimo"),
                        rs.getString("data_devolucao"),
                        livro,
                        usuario
                );

                emprestimos.add(emprestimo);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar empréstimos: " + e.getMessage());
        }

        return emprestimos;
    }
}