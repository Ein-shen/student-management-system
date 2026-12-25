import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentController {
    private Scanner sc = new Scanner(System.in);
    private StudentService service = new StudentService();

    public void startApp() {
        while(true){
            showMenu();
            try{
                int choice = sc.nextInt();
                switch(choice){
                    case 1: 
                        addStudent();
                        break;
                    case 2:
                        service.viewAllStudent();
                        break;
                    case 3:
                        System.out.println("Application closed. thankyou!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Please select again");

                }
            }catch (InputMismatchException e){
                System.out.println("Please enter numeric value only");
                sc.nextLine(); //clear buffer
            }
        }
    }
    //Menu display
    private void showMenu(){
        System.out.println("\n--------Student Management System--------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Student");
        System.out.println("3. Exit");
        System.out.println("Enter your choice:");
    }

    //Logic add student
    private void addStudent(){
        try{
            System.out.println("Enter Student ID: ");
            int id = sc.nextInt();
            System.out.println("Enter Student NAme: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.println("Enter Marks: ");
            int marks = sc.nextInt();
            if(marks<0 || marks>100){
                throw new InvalidStudentDataException("marks must be between 0 to 100");
            }

            System.out.println("Enter Attendance: ");
            int attendance = sc.nextInt();
            if(attendance<0||attendance>100){
                throw new InvalidStudentDataException("Attendance must be between 0 to 100");
            }

            System.out.println("Enter Fees");
            double fees = sc.nextDouble();
            if(fees<0){
                throw new InvalidStudentDataException("Fees cannot be negative");
            }

            Student student = new Student(id,name,marks,attendance,fees);
            service.addStudent(student);

        }catch (InvalidStudentDataException e){
            System.out.println("Validation error: "+e.getMessage());
        }
    }
}