package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Animal;
import modelo.Consulta;
import modelo.Veterinario;

/**
 * DAO da entidade Consulta (operação que liga Animal + Veterinario).
 */
public class ConsultaDAO {

    public void inserir(Consulta consulta) {
        String sql = "INSERT INTO consulta (data_consulta, motivo, valor, id_animal, id_veterinario) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDate(1, java.sql.Date.valueOf(consulta.getData()));
            stmt.setString(2, consulta.getMotivo());
            stmt.setDouble(3, consulta.getValor());
            stmt.setInt(4, consulta.getAnimal().getId());
            stmt.setInt(5, consulta.getVeterinario().getId());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    consulta.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir consulta: " + e.getMessage(), e);
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM consulta WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover consulta: " + e.getMessage(), e);
        }
    }

    public Consulta buscar(int id) {
        String sql = sqlBase() + " WHERE c.id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar consulta: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Consulta> listarTodos() {
        List<Consulta> consultas = new ArrayList<>();
        String sql = sqlBase() + " ORDER BY c.data_consulta DESC";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                consultas.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar consultas: " + e.getMessage(), e);
        }
        return consultas;
    }

    /** Junção das três tabelas para montar a consulta completa. */
    private String sqlBase() {
        return "SELECT c.id, c.data_consulta, c.motivo, c.valor, "
                + "a.id AS id_animal, a.nome AS nome_animal, a.especie AS especie_animal, "
                + "a.raca AS raca_animal, a.idade AS idade_animal, a.peso AS peso_animal, "
                + "v.id AS id_vet, v.nome AS nome_vet, v.cpf AS cpf_vet, v.telefone AS telefone_vet, "
                + "v.crmv AS crmv_vet, v.especialidade AS esp_vet "
                + "FROM consulta c "
                + "JOIN animal a ON a.id = c.id_animal "
                + "JOIN pessoa v ON v.id = c.id_veterinario";
    }

    private Consulta mapear(ResultSet rs) throws SQLException {
        Animal animal = new Animal();
        animal.setId(rs.getInt("id_animal"));
        animal.setNome(rs.getString("nome_animal"));
        animal.setEspecie(rs.getString("especie_animal"));
        animal.setRaca(rs.getString("raca_animal"));
        animal.setIdade(rs.getInt("idade_animal"));
        animal.setPeso(rs.getDouble("peso_animal"));

        Veterinario veterinario = new Veterinario();
        veterinario.setId(rs.getInt("id_vet"));
        veterinario.setNome(rs.getString("nome_vet"));
        veterinario.setCpf(rs.getString("cpf_vet"));
        veterinario.setTelefone(rs.getString("telefone_vet"));
        veterinario.setCrmv(rs.getString("crmv_vet"));
        veterinario.setEspecialidade(rs.getString("esp_vet"));

        Consulta consulta = new Consulta();
        consulta.setId(rs.getInt("id"));
        java.sql.Date data = rs.getDate("data_consulta");
        if (data != null) {
            consulta.setData(data.toLocalDate());
        }
        consulta.setMotivo(rs.getString("motivo"));
        consulta.setValor(rs.getDouble("valor"));
        consulta.setAnimal(animal);
        consulta.setVeterinario(veterinario);
        return consulta;
    }
}
