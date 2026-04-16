package controller;

import model.Course;
import model.Enrollment;
import model.User;
import service.StudentService;
import util.Validator;

import java.util.List;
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
            System.out.println("4. Open Course");
            System.out.println("5. View Enrolled Courses");
            System.out.println("6. Switch Mode");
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
                    enrollCourse();
                    break;
                case "4":
                    openCourse();
                    break;
                case "5":
                    viewEnrolledCourses();
                    break;
                case "6":
                    new InstructorController(currentUser).start();
                    return;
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

        List<Course> allCourses = studentService.getAllCourses();

        for(Course course : allCourses){
            printCourseWithStatus(course);
        }

    }
    private void printCourseWithStatus(Course course){
        String status = "";
        if(studentService.isInstructor(course, currentUser)){
            status = "[YOUR COURSE]";
        }
        else if(studentService.isEnrolled(course, currentUser)){
            status = "[ENROLLED]";
        }
        System.out.println(course +" " + status);
    }


    public void searchCourses(){
        System.out.println("\n--- Search Courses ---");
        System.out.println("1. Search by Category");
        System.out.println("2. Search by Price");
        System.out.println("3. Search by Category and Price");

        System.out.print("Choose : ");
        String choice = sc.nextLine().trim();
        switch (choice) {
            case "1":
                searchByCategory();
                break;
            case "2":
                searchByMaxPrice();
                break;
            case "3":
                searchByCategoryAndPrice();
                break;
            case "0":
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    public void searchByCategory(){
        System.out.print("Enter category to search: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty.");
            return;
        }
        List<Course> courseList = studentService.searchByCategory(category);
        printSearchResult(courseList,"Category: " + category );

    }

    public void searchByMaxPrice(){
        double price = readPrice();
        if (price < 0) return;

        List<Course> courseList = studentService.searchByMaxPrice(price);
        String label = price == 0 ? "Free courses only" : "Max price: $" + String.format("%.2f", price);
        printSearchResult(courseList, label);

    }

    public void searchByCategoryAndPrice() {
        System.out.print("Enter category to search: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty.");
            return;
        }

        double maxPrice = readPrice();
        if (maxPrice < 0) return;

        List<Course> results = studentService.searchByCategoryAndPrice(category, maxPrice);
        String label = "Category: " + category + (maxPrice == 0 ? " | Free only" : " | Max price: $" + String.format("%.2f", maxPrice));
        printSearchResult(results, label);
    }

    private double readPrice() {
        while (true) {
            System.out.print("Enter max price (0 for free only): ");
            String input = sc.nextLine().trim();
            if (Validator.isValidPrice(input)) {
                return Double.parseDouble(input);
            }
            System.out.println("Enter a valid price (0 or above).");
        }
    }

    private void printSearchResult(List<Course> results, String label){
        System.out.println("\n--- Search Results [" + label + "] ---");
        if (results.isEmpty()) {
            System.out.println("No courses found matching your search.");
            return;
        }
        for (Course course : results) {
            printCourseWithStatus(course);
        }
    }

    public void enrollCourse(){
        System.out.println("\n--- Enroll in a Course ---");
        List<Course> courseList = studentService.getEnrollableCourses(currentUser);

        if(courseList.isEmpty()){
            System.out.println("No courses available to enroll in");
            return ;
        }

        System.out.println("Available Courses: ");
        for(Course course : courseList){
            System.out.println(course);
        }

        System.out.print("\nEnter Course ID to enroll: ");
        String courseId = sc.nextLine().trim();

        Course course = courseList.stream()
                .filter(c -> c.getId().equals(courseId))
                .findFirst()
                .orElse(null);

        if (course == null) {
            System.out.println("Course not found. Please check the ID.");
            return;
        }

        if (studentService.isInstructor(course, currentUser)) {
            System.out.println("This is your own course (\"" + course.getTitle() + "\"). You cannot enroll in a course you instruct.");
            return;
        }

        if (studentService.isEnrolled(course, currentUser)) {
            System.out.println("You are already enrolled in \"" + course.getTitle() + "\".");
            return;
        }

        System.out.println("\nCourse: " + course.getTitle());
        System.out.println("Price : " + (course.isFree() ? "FREE" : "$" + String.format("%.2f", course.getPrice())));
        boolean confirm;

        while(true){
            System.out.print("Confirm enrollment? (y/n): ");
            String choice = sc.nextLine().trim().toLowerCase();
            switch (choice){
                case "y":
                     confirm = studentService.enrollInCourse(course, currentUser);
                     break;
                case "n":
                    System.out.println("Enrollment cancelled.");
                    return;
                default:
                    System.out.println("Invalid choice, Please try again");
                    continue;
            }
            break;
        }

        if(confirm){
            System.out.println("Successfully enrolled in \"" + course.getTitle() + "\"!");
        }
        else{
            System.out.println("Enrollment failed. Please try again.");
        }

    }

    public void viewEnrolledCourses(){
        System.out.println("\n--- My Enrolled Courses ---");
        List<Course> enrolled = studentService.getEnrolledCourses(currentUser);

        if (enrolled.isEmpty()) {
            System.out.println("You are not enrolled in any courses yet.");
            return;
        }

        for (Course course : enrolled) {
            System.out.println(course);
        }
    }


    public void openCourse(){
        System.out.println("\n--- My Enrolled Courses ---");
        List<Course> enrolled = studentService.getEnrolledCourses(currentUser);

        if(enrolled.isEmpty()){
            System.out.println("You are not enrolled in any course");
            return;
        }

        for (Course c : enrolled) {
            System.out.println(c);
        }

        System.out.print("Enter Course ID: ");
        String id = sc.nextLine();

        Course course = enrolled.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {
            System.out.println("Invalid ID");
            return;
        }

        Enrollment enrollment = studentService.getEnrollment(currentUser, course);
        new LearningProgressController(enrollment).start();

    }

}
