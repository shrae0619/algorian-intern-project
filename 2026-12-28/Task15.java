import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class RetrieveMedicineData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Task13";
        String userName = "root";
        String password = "Shrith@21";
        String primaryKeyQuery = "SELECT * FROM medicines WHERE medicine_id = ?";
        String nonPrimaryKeyQuery = "SELECT * FROM medicines WHERE medicine_name = ?";
        try (Connection connection = DriverManager.getConnection(url, userName, password)) {
            System.out.println("===== Retrieve Using Primary Key =====");
            try (PreparedStatement preparedStatement = connection.prepareStatement(primaryKeyQuery)) {
                preparedStatement.setInt(1, 2);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        System.out.println("Medicine ID: " + resultSet.getInt("medicine_id"));
                        System.out.println("Medicine Name: " + resultSet.getString("medicine_name"));
                        System.out.println("Manufacturer: " + resultSet.getString("manufacturer"));
                        System.out.println("Price: " + resultSet.getDouble("price"));
                        System.out.println("Quantity: " + resultSet.getInt("quantity"));
                    } else {
                        System.out.println("Medicine not found!");
                    }
                }
            }
            System.out.println("\n===== Retrieve Without Primary Key =====");
            try (PreparedStatement preparedStatement = connection.prepareStatement(nonPrimaryKeyQuery)) {
                preparedStatement.setString(1, "Dolo 360");
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        System.out.println("Medicine ID: " + resultSet.getInt("medicine_id"));
                        System.out.println("Medicine Name: " + resultSet.getString("medicine_name"));
                        System.out.println("Manufacturer: " + resultSet.getString("manufacturer"));
                        System.out.println("Price: " + resultSet.getDouble("price"));
                        System.out.println("Quantity: " + resultSet.getInt("quantity"));
                    } else {
                        System.out.println("Medicine not found!");
                    }
                }
            }
        }catch (SQLException exception) {
            exception.printStackTrace();
        }
    }
}
