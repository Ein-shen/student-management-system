
import java.util.Scanner;

public class StudentController {
    private Scanner sc = new Scanner(System.in);
    private StudentService service = new StudentService();

    public void startApp() {
        while(true){
            showMenu();
        }
    }
    private void showMenu(){
        System.out.println("\n--------Student Management System--------");
         System.out.println("1. Add Student");
          System.out.println("2. View All Student");
           System.out.println("3. Exit");
            System.out.println("Enter your choice:");
    }
}
