
import java.util.ArrayList;

public class StudentService {
    //collection to store studen object
    private ArrayList<Student> studentList = new ArrayList<>();
    

    //Add student
    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println("Student added successfully!");
    }
}
