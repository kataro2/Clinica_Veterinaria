package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por abrir conexões com o banco de dados MySQL.
 * Não é Singleton: cada chamada devolve uma nova conexão que deve ser
 * fechada por quem a utilizou (try-with-resources nos DAOs).
 */
public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/clinica_veterinaria"
            + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USUARIO = "root";
    private static final String SENHA = "katia67";

    public static Connection obterConexao() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL (com.mysql.cj.jdbc.Driver) não encontrado. "
                    + "Verifique a dependência mysql-connector-j no projeto.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
