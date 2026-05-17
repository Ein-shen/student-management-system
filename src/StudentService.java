
import java.util.ArrayList;

public class StudentService {
    //collection to store studen object
    private ArrayList<Student> studentList = new ArrayList<>();
    

    //Add student
    public void addStudent(Student student) throws InvalidStudentDataException {
        studentList.add(student);
        if(student==null){
            System.out.println("Student Object is null ");
            return;
        }
        if(student.getMarks()<0){
            System.out.println("Marks cannot be negative");
            return;
        }
        if(student.getAttendance()<0 || student.getAttendance()>100){
            System.out.println("Attendance must be between 0 to 100");
            return;
        }
        if(student.getFees()<0){
            System.out.println("Fees cannot be negative");
            return;
        }
        // studentList.add(student);
        System.out.println("Student added successfully!");
    }

    //view all student
    public void viewAllStudent() {
        if(studentList.isEmpty()) {
            System.out.println("No Student Record Found. ");
        }else {
            for(Student s:studentList){
                System.out.println(s);// class toString()method automatically
            }
        }
    }

    //DELETE STUDEN BY ID
       public boolean deleteStudent(int id) throws StudentNotFound{
        boolean removed = false;
        for (Student s:studentList){
            if (s.getStudentId()==id){
                studentList.remove(s);
                removed = true;
                System.out.println("Student deleted successfully!");
                break;
            }
        }
        if (!removed){
            throw new StudentNotFound("Student not found");
        }
        return removed;
    }

    //Update stusdent marks, attendance, fees
    public boolean updateStudent(int id, int marks, int attendance, double fees){
       for (Student s:studentList){
         if (s.getStudentId()==id){
            s.setMarks(marks);
            s.setAttendance(attendance);
            s.setFees(fees);
            System.out.println("Student updated successfully!");
            return true;
        }
       }
        System.out.println("Student with ID: "+id+ "not found.");
        return false;
    }
     
}
