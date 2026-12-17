import java.util.*;

class Employee{

    private int employee_id;
    private String employee_name;
    private String employee_dept;
    private double employee_salary;

    // Initialize employee details
    Employee (int employee_id, String employee_name, String employee_dept, double employee_salary){
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_dept = employee_dept;
        setEmployeeSalary(employee_salary);
    }

    // Getter methods
    public int getEmployeeId() {
        return employee_id;
    }
    public String getEmployeeName() {
        return employee_name;
    }
    public String getEmployeeDepartment() {
        return employee_dept;
    }
    public double getEmployeeSalary() {
        return employee_salary;
    }

    // Setter methods
    public void setEmployeeName(String employee_name) {
        this.employee_name = employee_name;
    }
    public void setEmployeeDepartment(String employee_dept) {
        this.employee_dept = employee_dept;
    }
    public boolean setEmployeeSalary(double employee_salary) {
        if (validateSalary(employee_salary)) {
            this.employee_salary = employee_salary;
            return true;
        } else {
            System.out.println("Invalid Salary!");
            return false;
        }
    }

    // Validate salary
    private boolean validateSalary(double employee_salary) {
        return employee_salary > 0;
    }

    // Display employee details
    public void display() {
        if (validateSalary(getEmployeeSalary())) {
            System.out.println("-----Employee Details-----");
            System.out.println("Employee ID         : " + getEmployeeId());
            System.out.println("Employee Name       : " + getEmployeeName());
            System.out.println("Employee Department : " + getEmployeeDepartment());
            System.out.println("Employee Salary     : " + getEmployeeSalary());
            System.out.println();
        }
        else {
            System.out.println("Invalid Employee Details!");
        }
    }
}
class Task2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> e = new ArrayList<>();

        System.out.println("Enter no.of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input and display each employee record (1 to n)
        for (int i = 1; i <= n; i++) {
            int employee_id = i;

            System.out.println("Enter employee name: ");
            String employee_name = sc.nextLine();

            System.out.println("Enter employee department: ");
            String employee_dept = sc.nextLine();

            System.out.println("Enter employee salary: ");
            double employee_salary = sc.nextDouble();
            sc.nextLine();

            Employee e1 = new Employee(employee_id, employee_name, employee_dept, employee_salary);
            e.add(e1); // Store current employee record
            e1.display(); // Display current employee record
        }

        // Update an employee record if requested
        System.out.println("Do you want to update employee details? (yes/no)");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {

            System.out.println("Enter employee ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (id >= 1 && id <= e.size()) {
                Employee emp = e.get(id - 1);

                System.out.println("Enter new employee name: ");
                String name = sc.nextLine();
                emp.setEmployeeName(name);

                System.out.println("Enter new department: ");
                String dept = sc.nextLine();
                emp.setEmployeeDepartment(dept);

                System.out.println("Enter new salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                if (emp.setEmployeeSalary(salary)) {
                    System.out.println("Employee details updated!");
                }
                else {
                    System.out.println("Employee details partially updated. Salary was not changed.");
                }
            }
            else{
                System.out.println("Employee not found!");
            }
        }

        // Display all employee records after the update process
        System.out.println("-----Final Employee List-----");
        for (Employee employee : e) {
            employee.display();
        }
    }
}
