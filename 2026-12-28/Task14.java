import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

class MedicineInventoryCRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/Task13";
    private static final String USERNAME = "root";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    private static final Scanner scanner = new Scanner(System.in);

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    private static void addMedicine() {
        String query = "INSERT INTO medicines (medicine_name, manufacturer, price, quantity) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            System.out.print("Enter medicine name: ");
            String medicineName = scanner.nextLine();

            System.out.print("Enter manufacturer: ");
            String manufacturer = scanner.nextLine();

            System.out.print("Enter price: ");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (price <= 0 || quantity < 0) {
                System.out.println("Invalid price or quantity.");
                return;
            }

            preparedStatement.setString(1, medicineName);
            preparedStatement.setString(2, manufacturer);
            preparedStatement.setDouble(3, price);
            preparedStatement.setInt(4, quantity);

            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Medicine added successfully!");
            }
        } catch (SQLException | NumberFormatException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }
    private static void displayMedicines() {
        String query = "SELECT * FROM medicines";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            System.out.println("\n--- Pharmacy Medicine Inventory ---");
            while (resultSet.next()) {
                System.out.println("Medicine ID: " + resultSet.getInt("medicine_id"));
                System.out.println("Medicine Name: " + resultSet.getString("medicine_name"));
                System.out.println("Manufacturer: " + resultSet.getString("manufacturer"));
                System.out.println("Price: " + resultSet.getDouble("price"));
                System.out.println("Quantity: " + resultSet.getInt("quantity"));
                System.out.println("----------------------------------");
            }
        } catch (SQLException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }
    private static void updateMedicine() {
        String query = "UPDATE medicines SET price = ?, quantity = ? WHERE medicine_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            System.out.print("Enter medicine ID to update: ");
            int medicineId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new price: ");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter new quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (price <= 0 || quantity < 0) {
                System.out.println("Invalid price or quantity.");
                return;
            }

            preparedStatement.setDouble(1, price);
            preparedStatement.setInt(2, quantity);
            preparedStatement.setInt(3, medicineId);

            int rowsUpdated = preparedStatement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Medicine updated successfully!");
            } else {
                System.out.println("Medicine ID not found.");
            }
        } catch (SQLException | NumberFormatException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void deleteMedicine() {
        String query = "DELETE FROM medicines WHERE medicine_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            System.out.print("Enter medicine ID to delete: ");
            int medicineId = Integer.parseInt(scanner.nextLine());

            preparedStatement.setInt(1, medicineId);

            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Medicine deleted successfully!");
            } else {
                System.out.println("Medicine ID not found.");
            }
        } catch (SQLException | NumberFormatException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Hospital Pharmacy Inventory =====");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Update Medicine");
            System.out.println("4. Delete Medicine");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addMedicine();
                        break;
                    case 2:
                        displayMedicines();
                        break;
                    case 3:
                        updateMedicine();
                        break;
                    case 4:
                        deleteMedicine();
                        break;
                    case 5:
                        System.out.println("Exiting Pharmacy Inventory System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException exception) {
                choice = 0;
                System.out.println("Please enter a valid number.");
            }
        } while (choice != 5);
        scanner.close();
    }
}
