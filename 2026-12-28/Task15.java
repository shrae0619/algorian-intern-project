import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

class RetrieveDataWithoutPrimaryKey {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Task13";
        String userName = "root";
        String password = System.getenv("DB_PASSWORD");

        String query = "SELECT * FROM medicines";

        try (Connection connection = DriverManager.getConnection(url, userName, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            System.out.println("===== Hospital Pharmacy Inventory =====");

            while (resultSet.next()) {

                String medicineName = resultSet.getString("medicine_name");
                String manufacturer = resultSet.getString("manufacturer");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");

                System.out.println("Medicine Name: " + medicineName);
                System.out.println("Manufacturer: " + manufacturer);
                System.out.println("Price: " + price);
                System.out.println("Quantity: " + quantity);
                System.out.println("--------------------------------------");
            }
        }catch (SQLException exception) {
            exception.printStackTrace();
        }
    }
}