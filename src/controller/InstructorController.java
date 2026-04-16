package controller;
import model.User;
import service.InstructorService;
import util.Validator;
import model.Course;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class InstructorController {

    private final Scanner sc = new Scanner(System.in);
    private final InstructorService instructorService = new InstructorService();

    private final User currentUser ;

    public InstructorController(User u){
        this.currentUser = u;
    }

    public void start(){
        System.out.println("\n--- Instructor Mode ---");

        boolean back = false;
        while(!back) {
            System.out.println("\n--- Instructor Menu ---");
            System.out.println("1. View My Courses");
            System.out.println("2. Manage Course");
            System.out.println("3. Create New Course");
            System.out.println("4. Switch Mode");
            System.out.println("0. Back");
            System.out.print("Choose : ");
            switch (sc.nextLine().trim()){
                case "1":
                    viewMyCourses();
                    break;
                case "2":
                    manageCourse();
                    break;
                case "3":
                    createCourse();
                    break;
                case "4":
                    new StudentController(currentUser).start();
                    return;
                case "0":
                    back = true;
                    break;
                default:
                    break;
            }
        }
    }

    private void viewMyCourses(){
        System.out.println("\n--- My Courses ---");
        List<Course> myCourses = instructorService.getMyCourses(currentUser);

        if (myCourses.isEmpty()) {
            System.out.println("You have not created any courses yet.");
            return;
        }
        for (Course c : myCourses) {
            System.out.println(c);
        }

    }

    private void createCourse(){
        System.out.println("\n Create Course");
        String title;

        while(true){
            System.out.print("Title : ");
            title = sc.nextLine().trim();
            if(Validator.isValidTitle(title)){
                break;
            }
            System.out.println("Title must be at least 3 characters long.");
        }

        System.out.print("Description : ");
        String description = sc.nextLine().trim();

        System.out.print("Categories (comma separated): ");
        String categoriesStr = sc.nextLine().trim();

        Set<String> categories = new HashSet<>();
        if(!categoriesStr.isEmpty()){
            String[] categoriesArr = categoriesStr.split(",");
            for(String category : categoriesArr){
                categories.add(category.trim());
            }
        }

        double price ;
        while(true){
            System.out.print("Price (0 for free): ");
            String priceStr = sc.nextLine().trim();
            if(Validator.isValidPrice(priceStr)){
                price = Double.parseDouble(priceStr);
                break;
            }
            System.out.println("Enter a valid price (0 or above) ");
        }

        Course course = instructorService.createCourse(title,description,categories,price,currentUser);
        System.out.println("Course successfully created : " + course);
    }

    public void manageCourse(){

        List<Course> myCourses = instructorService.getMyCourses(currentUser);
        if(myCourses.isEmpty()){
            System.out.println("You have not created any courses yet.");
            return;
        }

        for (Course c : myCourses) {
            System.out.println(c);
        }

        System.out.println("\nManage Course");
        System.out.print("Enter Course ID to manage: ");
        String courseId = sc.nextLine().trim();

        Course course = instructorService.getCourseById(courseId);

        if(course==null){
            System.out.println("Course not found");
            return;
        }

        if(!currentUser.equals(course.getInstructor())){
            System.out.println("You do not own this course");
            return;
        }

        new CourseController(course).start();
    }

}