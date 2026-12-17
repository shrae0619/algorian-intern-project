import java.util.Optional;

class StudentNotFoundException extends Exception{
    StudentNotFoundException(String message){
        super(message);
    }
}

class Students {
    private int studentId;
    private String studentName;
    private String studentEmail;
    Students (int studentId, String studentName, String studentEmail) {
        if(!validateStudentId(studentId)){
            throw new IllegalArgumentException("Invalid Student ID!");
        }
        if(!validateStudentName(studentName)){
            throw new IllegalArgumentException("Invalid Student Name!");
        }
        if(!validateStudentEmail(studentEmail)){
            throw new IllegalArgumentException("Invalid Student Email !");
        }
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
    }
    //validation
    private boolean validateStudentId(int studentId) {
        return studentId > 0;
    }
    private boolean validateStudentName(String studentName) {
        return studentName != null && !studentName.isBlank();
    }
    private boolean validateStudentEmail(String studentEmail) {
        return studentEmail != null && !studentEmail.isBlank();
    }
    //getter methods
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public String getStudentEmail() {
        return studentEmail;
    }
    //display
    public void display() {
        System.out.println("----- Student Details -----");
        System.out.println("Student ID      : " + getStudentId());
        System.out.println("Student Name : " + getStudentName());
        System.out.println("Student Email   : " + getStudentEmail());
    }
}

class StudentService {
    Optional<Students> findStudentById(int studentId) {
        if (studentId == 101) {
            Students student = new Students(101, "Shrae", "shrae0619@gmail.com");
            return Optional.of(student);
        }
        else {
            return Optional.empty();
        }
    }

    Students getStudentById(int studentId) throws StudentNotFoundException {
        Optional<Students> optionalStudent = findStudentById(studentId);
        return optionalStudent.orElseThrow(() -> new StudentNotFoundException("Student not found!"));
    }
}

class StudentApp {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        // Existing student
        try {
            Students student = studentService.getStudentById(101);
            student.display();
        }
        catch (StudentNotFoundException exception) {
            System.out.println(exception.getMessage());
        }

        // Non-existing student
        try {
            Students student = studentService.getStudentById(102);
            student.display();
        }
        catch (StudentNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }
}

