


public class Student {

    // Instance Variables
    private int studentId;
    private String studentName;
    private int marks;
    private int attendance;
    private double fees;

    // Default Constructor
    public Student() {

    }

    // Parameterized Constructor
    public Student(int studentId, String studentName, int marks, int attendance, double fees) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
        this.attendance = attendance;
        this.fees = fees;
    }

    // Getter and Setter for studentId
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    // Getter and Setter for studentName
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // Getter and Setter for marks
    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Getter and Setter for attendance
    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    // Getter and Setter for fees
    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    @Override
    public String toString() {
      return "Student [studentId=" + studentId + ", studentName=" + studentName + ", marks=" + marks + ", attendance="
            + attendance + ", fees=" + fees + "]";
    }

    
    
}
