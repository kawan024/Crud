import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaController {

    // Insere um novo registro no banco SQLite
    public void salvar(String nome, int idade) {
        String sql = "INSERT INTO pessoas(nome, idade) VALUES(?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nome);
            pstmt.setInt(2, idade);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // Busca todas as pessoas no banco para preencher a JTable
    public List<Pessoa> listarTodas() {
        List<Pessoa> lista = new ArrayList<>();
        String sql = "SELECT * FROM pessoas";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pessoa p = new Pessoa(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("idade")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    // Remove do banco utilizando o ID passado pela JTable
    public void deletar(int id) {
        String sql = "DELETE FROM pessoas WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }
}