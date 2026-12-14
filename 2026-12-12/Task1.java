import java.util.*;
class Student{

    int student_id;
    String student_name;
    double student_gpa;
    String student_department;

    Student(int student_id, String student_name, double student_gpa, String student_department){
        this.student_id = student_id;
        this.student_name = student_name;
        this.student_gpa = student_gpa;
        this.student_department = student_department;
    }

    public String toString(){
        return  "ID         : " + student_id + "\n" +
                "Name       : " + student_name + "\n" +
                "GPA        : " + student_gpa + "\n" +
                "Department : " + student_department ;
    }
}
class Task1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int student_id = 0;
        String student_name;
        double student_gpa;
        String student_department;

        ArrayList<Student> s = new ArrayList<>();

        System.out.println("Enter no.of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input loop: Enters student records from 1 to n.
        for(int i = 1; i<=n; i++){
            student_id = i;

            System.out.println("Enter student name: ");
            student_name = sc.nextLine();

            System.out.println("Enter student gpa: ");
            student_gpa = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter student department: ");
            student_department = sc.nextLine();

            s.add(new Student(student_id, student_name, student_gpa, student_department)); // Store current student record
        }

        Iterator<Student> it = s.iterator();
        System.out.println("-----Student Details-----");

        // Display loop: Displays all stored records, from first to last.
        while(it.hasNext()){
            System.out.println(it.next());
            System.out.println();
        }
    }
}
