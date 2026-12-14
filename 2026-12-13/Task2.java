import java.util.*;

class Employee{
    int employee_id;
    String employee_name;
    String employee_dept;
    double employee_salary;
    Employee(int employee_id, String employee_name, String employee_dept, double employee_salary){
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_dept = employee_dept;
        this.employee_salary = employee_salary;
    }
    public void display(){
        if(validate_salary(employee_salary)){
            System.out.println("-----Employee Details-----");
            System.out.println("Employee ID         : " + employee_id);
            System.out.println("Employee Name       : " + employee_name);
            System.out.println("Employee Department : " + employee_dept);
            System.out.println("Employee Salary     : " + employee_salary);
            System.out.println();
        }
        else{
            System.out.println("Invalid Employee Details!");
        }
    }
    private boolean validate_salary(double employee_salary){
        if(employee_salary>0){
            System.out.println("Valid salary!");
            return true;
        }
        else{
            System.out.println("Invalid salary!");
            return false;
        }
    }
}
class Task2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int employee_id = 0;
        String employee_name;
        String employee_dept;
        double employee_salary;
        ArrayList<Employee> e = new ArrayList<>();
        System.out.println("Enter no.of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 1; i<=n; i++){
            employee_id = i ;
            System.out.println("Enter employee name : ");
            employee_name = sc.nextLine();
            System.out.println("Enter employee department: ");
            employee_dept = sc.nextLine();
            System.out.println("Enter employee salary: ");
            employee_salary = sc.nextDouble();
            sc.nextLine();
            Employee e1 = new Employee(employee_id, employee_name, employee_dept, employee_salary);
            e.add(e1);
            e1.display();
        }

    }
}
