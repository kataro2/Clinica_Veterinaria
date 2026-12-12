package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Pessoa;
import modelo.Tutor;
import modelo.Veterinario;

/**
 * DAO da hierarquia Pessoa (Tutor e Veterinario).
 * As duas subclasses ficam na MESMA tabela ("pessoa"), diferenciadas
 * pela coluna "tipo". Aqui aparece a leitura polimórfica: dependendo do
 * tipo gravado, instanciamos Tutor ou Veterinario.
 */
public class PessoaDAO {

    public void inserir(Pessoa pessoa) {
        String sql = "INSERT INTO pessoa (nome, cpf, telefone, tipo, endereco, crmv, especialidade) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            stmt.setString(3, pessoa.getTelefone());
            stmt.setString(4, pessoa.getTipo());

            if (pessoa instanceof Tutor tutor) {
                stmt.setString(5, tutor.getEndereco());
                stmt.setString(6, null);
                stmt.setString(7, null);
            } else if (pessoa instanceof Veterinario veterinario) {
                stmt.setString(5, null);
                stmt.setString(6, veterinario.getCrmv());
                stmt.setString(7, veterinario.getEspecialidade());
            } else {
                stmt.setString(5, null);
                stmt.setString(6, null);
                stmt.setString(7, null);
            }

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pessoa.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir pessoa: " + e.getMessage(), e);
        }
    }

    public void atualizar(Pessoa pessoa) {
        String sql = "UPDATE pessoa SET nome = ?, cpf = ?, telefone = ?, tipo = ?, "
                + "endereco = ?, crmv = ?, especialidade = ? WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            stmt.setString(3, pessoa.getTelefone());
            stmt.setString(4, pessoa.getTipo());

            if (pessoa instanceof Tutor tutor) {
                stmt.setString(5, tutor.getEndereco());
                stmt.setString(6, null);
                stmt.setString(7, null);
            } else if (pessoa instanceof Veterinario veterinario) {
                stmt.setString(5, null);
                stmt.setString(6, veterinario.getCrmv());
                stmt.setString(7, veterinario.getEspecialidade());
            } else {
                stmt.setString(5, null);
                stmt.setString(6, null);
                stmt.setString(7, null);
            }

            stmt.setInt(8, pessoa.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar pessoa: " + e.getMessage(), e);
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM pessoa WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover pessoa: " + e.getMessage(), e);
        }
    }

    public Pessoa buscar(int id) {
        String sql = "SELECT * FROM pessoa WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pessoa: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Pessoa> listarTodos() {
        return listar("SELECT * FROM pessoa ORDER BY nome");
    }

    public List<Pessoa> listarPorTipo(String tipo) {
        List<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoa WHERE tipo = ? ORDER BY nome";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, tipo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    pessoas.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pessoas: " + e.getMessage(), e);
        }
        return pessoas;
    }

    private List<Pessoa> listar(String sql) {
        List<Pessoa> pessoas = new ArrayList<>();
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pessoas.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pessoas: " + e.getMessage(), e);
        }
        return pessoas;
    }

    /** Cria a subclasse correta (Tutor ou Veterinario) a partir da coluna "tipo". */
    private Pessoa mapear(ResultSet rs) throws SQLException {
        Pessoa pessoa;
        if ("VETERINARIO".equalsIgnoreCase(rs.getString("tipo"))) {
            Veterinario veterinario = new Veterinario();
            veterinario.setCrmv(rs.getString("crmv"));
            veterinario.setEspecialidade(rs.getString("especialidade"));
            pessoa = veterinario;
        } else {
            Tutor tutor = new Tutor();
            tutor.setEndereco(rs.getString("endereco"));
            pessoa = tutor;
        }
        pessoa.setId(rs.getInt("id"));
        pessoa.setNome(rs.getString("nome"));
        pessoa.setCpf(rs.getString("cpf"));
        pessoa.setTelefone(rs.getString("telefone"));
        return pessoa;
    }
}
