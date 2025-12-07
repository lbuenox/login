import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Conexao {

    // Dados do banco
    private static final String URL = "jdbc:mysql://localhost:3306/login"; // Nome do banco: login
    private static final String USER = "lari";
    private static final String PASSWORD = "Lari0502@";

    // Método para obter a conexão
    public static Connection getConnection() {
        try {
            // Retorna a conexão
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

