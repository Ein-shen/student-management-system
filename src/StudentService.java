
import java.util.ArrayList;

public class StudentService {
    //collection to store studen object
    private ArrayList<Student> studentList = new ArrayList<>();
    

    //Add student
    public void addStudent(Student student) {
        studentList.add(student);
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
}
