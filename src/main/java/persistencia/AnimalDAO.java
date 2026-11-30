package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Animal;
import modelo.Tutor;

/**
 * DAO da entidade Animal. CRUD completo usando sempre PreparedStatement.
 */
public class AnimalDAO {

    public void inserir(Animal animal) {
        String sql = "INSERT INTO animal (nome, especie, raca, idade, peso, id_tutor) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setInt(4, animal.getIdade());
            stmt.setDouble(5, animal.getPeso());
            stmt.setInt(6, animal.getTutor().getId());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    animal.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir animal: " + e.getMessage(), e);
        }
    }

    public void atualizar(Animal animal) {
        String sql = "UPDATE animal SET nome = ?, especie = ?, raca = ?, idade = ?, "
                + "peso = ?, id_tutor = ? WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setInt(4, animal.getIdade());
            stmt.setDouble(5, animal.getPeso());
            stmt.setInt(6, animal.getTutor().getId());
            stmt.setInt(7, animal.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar animal: " + e.getMessage(), e);
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM animal WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover animal: " + e.getMessage(), e);
        }
    }

    public Animal buscar(int id) {
        String sql = sqlBase() + " WHERE a.id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar animal: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Animal> listarTodos() {
        List<Animal> animais = new ArrayList<>();
        String sql = sqlBase() + " ORDER BY a.nome";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                animais.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar animais: " + e.getMessage(), e);
        }
        return animais;
    }

    /** Consulta com junção para trazer também os dados do tutor (chave estrangeira). */
    private String sqlBase() {
        return "SELECT a.id, a.nome, a.especie, a.raca, a.idade, a.peso, a.id_tutor, "
                + "p.nome AS tutor_nome, p.cpf AS tutor_cpf, p.telefone AS tutor_telefone, "
                + "p.endereco AS tutor_endereco "
                + "FROM animal a JOIN pessoa p ON p.id = a.id_tutor";
    }

    private Animal mapear(ResultSet rs) throws SQLException {
        Tutor tutor = new Tutor();
        tutor.setId(rs.getInt("id_tutor"));
        tutor.setNome(rs.getString("tutor_nome"));
        tutor.setCpf(rs.getString("tutor_cpf"));
        tutor.setTelefone(rs.getString("tutor_telefone"));
        tutor.setEndereco(rs.getString("tutor_endereco"));

        Animal animal = new Animal();
        animal.setId(rs.getInt("id"));
        animal.setNome(rs.getString("nome"));
        animal.setEspecie(rs.getString("especie"));
        animal.setRaca(rs.getString("raca"));
        animal.setIdade(rs.getInt("idade"));
        animal.setPeso(rs.getDouble("peso"));
        animal.setTutor(tutor);
        return animal;
    }
}
