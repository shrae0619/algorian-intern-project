import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Task13 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Task13";
        String username = "root";
        String password = System.getenv("DB_PASSWORD");

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connected to MySQL successfully!");

        } catch (SQLException exception) {
            System.out.println("Connection failed!");
            exception.printStackTrace();
        }
    }
}
