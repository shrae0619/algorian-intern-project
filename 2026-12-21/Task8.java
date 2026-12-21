import java.time.LocalDate;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

class MedicineNotFoundException extends RuntimeException {
    MedicineNotFoundException(String message) {
        super(message);
    }
}

class Medicine {
    private final int medicineId;
    private final String medicineName;
    private final String category;
    private final double price;
    private int stockQuantity;
    private final int minimumStock;
    private final LocalDate expiryDate;

    Medicine(int medicineId, String medicineName, String category, double price, int stockQuantity, int minimumStock, LocalDate expiryDate) {
        if (medicineId <= 0 || medicineName == null || medicineName.trim().isEmpty() || category == null || category.trim().isEmpty() || price <= 0 || stockQuantity < 0 || minimumStock < 0 || expiryDate == null) {
            throw new IllegalArgumentException("Invalid medicine details");
        }
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.minimumStock = minimumStock;
        this.expiryDate = expiryDate;
    }

    //getter methods
    int getMedicineId() {
        return medicineId;
    }
    String getMedicineName() {
        return medicineName;
    }
    String getCategory() {
        return category;
    }
    double getPrice() {
        return price;
    }
    int getStockQuantity() {
        return stockQuantity;
    }
    int getMinimumStock() {
        return minimumStock;
    }
    LocalDate getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {
        return "Medicine ID: " + medicineId
                + ", Name: " + medicineName
                + ", Category: " + category
                + ", Price: " + price
                + ", Stock: " + stockQuantity
                + ", Minimum Stock: " + minimumStock
                + ", Expiry Date: " + expiryDate;
    }
}

class MedicineFunctionalOperations {
    private final Predicate<Medicine> lowStockPredicate = medicine -> medicine.getStockQuantity() < medicine.getMinimumStock();
    private final Function<Medicine, Double> inventoryValueFunction = medicine -> medicine.getPrice() * medicine.getStockQuantity();
    private final Consumer<Medicine> medicineConsumer = System.out::println;
    private final Supplier<List<Medicine>> medicineSupplier = () -> {
                List<Medicine> medicineList = new ArrayList<>();
                medicineList.add(new Medicine(101, "Paracetamol", "Painkiller", 10.0, 120, 20, LocalDate.of(2027, 1, 15)));
                medicineList.add(new Medicine(102, "Amoxicillin", "Antibiotic", 25.0, 15, 30, LocalDate.of(2026, 12, 28)));
                medicineList.add(new Medicine(103, "Cetirizine", "Allergy", 8.0, 8, 15, LocalDate.of(2027, 6, 10)));
                medicineList.add(new Medicine(104, "Ibuprofen", "Painkiller", 15.0, 50, 20, LocalDate.of(2026, 12, 22)));
                medicineList.add(new Medicine(105, "Azithromycin", "Antibiotic", 40.0, 5, 25, LocalDate.of(2026, 12, 25)));
                return medicineList;
    };

    List<Medicine> getMedicineList() {
        return medicineSupplier.get();
    }

    void displayLowStockMedicines() {
        getMedicineList().stream().filter(lowStockPredicate).forEach(medicineConsumer);
    }

    void displayMedicinesByPrice() {
        getMedicineList().stream().sorted((medicine1, medicine2) -> Double.compare(medicine2.getPrice(), medicine1.getPrice())).forEach(medicineConsumer);
    }

    double calculateTotalInventoryValue() {
        return getMedicineList().stream().mapToDouble(inventoryValueFunction::apply).sum();
    }

    Optional<Medicine> findMostExpensiveMedicine() {
        return getMedicineList().stream().max(Comparator.comparingDouble(Medicine::getPrice));
    }

    Map<String, List<Medicine>> groupMedicinesByCategory() {
        return getMedicineList().stream().collect(Collectors.groupingBy(Medicine::getCategory));
    }

    Optional<Medicine> searchMedicineById(int medicineId) {
        return getMedicineList().stream().filter(medicine -> medicine.getMedicineId() == medicineId).findFirst();
    }

    Medicine findMedicineOrThrow(int medicineId) {
        return searchMedicineById(medicineId).orElseThrow(() -> new MedicineNotFoundException("Medicine with ID " + medicineId + " not found"));
    }

    long calculateDaysUntilExpiry(Medicine medicine) {
        return ChronoUnit.DAYS.between(LocalDate.now(), medicine.getExpiryDate());
    }

    String getExpiryStatus(Medicine medicine) {
        long daysRemaining = calculateDaysUntilExpiry(medicine);
        if (daysRemaining < 0) {
            return "Expired";
        }
        else if (daysRemaining <= 30) {
            return "Expiring Soon";
        }
        else {
            return "Safe";
        }
    }

    void displayExpiryReport() {
        getMedicineList().stream().sorted(Comparator.comparing(Medicine::getExpiryDate)).forEach(medicine -> System.out.println(medicine.getMedicineName() + " | Expiry: " + medicine.getExpiryDate() + " | Days Remaining: " + calculateDaysUntilExpiry(medicine) + " | Status: " + getExpiryStatus(medicine)));
    }

    void displayMedicine(Medicine medicine) {
        medicineConsumer.accept(medicine);
    }
}


class Task8 {
    public static void main(String[] args) {
        MedicineFunctionalOperations operations = new MedicineFunctionalOperations();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n========== MEDTRACK ==========");
            System.out.println("1. Display All Medicines");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Expiry Report");
            System.out.println("4. Sort Medicines by Price");
            System.out.println("5. Total Inventory Value");
            System.out.println("6. Category-Wise Report");
            System.out.println("7. Search Medicine");
            System.out.println("8. Find Most Expensive Medicine");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    operations.getMedicineList().forEach(operations::displayMedicine);
                    break;
                case 2:
                    operations.displayLowStockMedicines();
                    break;
                case 3:
                    operations.displayExpiryReport();
                    break;
                case 4:
                    operations.displayMedicinesByPrice();
                    break;
                case 5:
                    System.out.println("Total Inventory Value: Rs." + operations.calculateTotalInventoryValue());
                    break;
                case 6:
                    Map<String, List<Medicine>> categoryReport = operations.groupMedicinesByCategory();
                    categoryReport.forEach((category, medicines) -> {System.out.println("\nCategory: " + category);medicines.forEach(operations::displayMedicine);});
                    break;
                case 7:
                    System.out.print("Enter Medicine ID: ");
                    int medicineId = scanner.nextInt();
                    try {
                        Medicine medicine = operations.findMedicineOrThrow(medicineId);
                        System.out.println(medicine);
                    } catch (MedicineNotFoundException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 8:
                    Optional<Medicine> expensiveMedicine = operations.findMostExpensiveMedicine();
                    expensiveMedicine.ifPresent(operations::displayMedicine);
                    break;
                case 9:
                    System.out.println("Exiting MediTrack...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 9);

        scanner.close();
    }
}
