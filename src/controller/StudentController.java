package controller;

import dto.User;
import service.StudentService;

import java.util.Scanner;

public class StudentController {

    private final Scanner sc = new Scanner(System.in);
    private final StudentService studentService = new StudentService();

    private final User currentUser;

    public StudentController(User u){
        this.currentUser = u;
    }

    public void start(){
        System.out.println("\n--- Student Mode --- ");

        boolean back = false;
        while(!back){
            System.out.println("\n--- Student Menu --- ");
            System.out.println("1. Browse All Courses");
            System.out.println("2. Search Courses");
            System.out.println("3. Enroll in a new course");
            System.out.println("4. Start Course");
            System.out.println("5. Switch Mode");
            System.out.println("0. Back");

            System.out.print("Choose: ");
            switch(sc.nextLine().trim()){
                case "1":
                    browseAllCourses();
                    break;
                case "2":
                    searchCourses();
                    break;
                case "3":
                    break;
                case "4":
                    break;
                case "5":
                    new InstructorController(currentUser).start();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again ");
            }
        }
    }

    public void browseAllCourses(){
        System.out.println("\n--- All Courses ---");
        studentService.getAllCourses().forEach(course -> System.out.println(course));
    }

    public void searchCourses(){
        System.out.println("Search based on Category");
        System.out.println("Search based on Price");
        System.out.print("Choose: ");



    }

}
