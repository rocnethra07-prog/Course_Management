package controller;

import dto.*;
import service.CourseService;
import util.Validator;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CourseController {

    private final Course currentCourse ;
    private final CourseService courseService = new CourseService();
    private final Scanner sc = new Scanner(System.in);

    public CourseController(Course course){
        this.currentCourse = course;
    }

    public void start(){

        boolean back = false;
        while(!back){
            System.out.println("Managing: " + currentCourse.getTitle());
            System.out.println("1. View course details");
            System.out.println("2. Edit Course");
            System.out.println("3. Delete Course");
            System.out.println("4. Manage Lessons");
            System.out.println("5. Manage Assignments");
            System.out.println("0. Back");

            System.out.print("Choose : ");

            switch(sc.nextLine().trim()){
                case "1":
                    viewCourseDetails();
                    break;
                case "2":
                    updateCourse();
                    break;
                case "3":
                    deleteCourse();
                    break;
                case "4":
                    manageLessons();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }

    public void viewCourseDetails() {
        System.out.println("\n--- Course Details ---");
        System.out.println("ID : " + currentCourse.getId());
        System.out.println("Title : " + currentCourse.getTitle());
        System.out.println("Description : " + currentCourse.getDescription());
        System.out.println("Price : " + (currentCourse.isFree() ? "FREE" : String.format("$%.2f", currentCourse.getPrice())));
        System.out.println("Categories : "+ currentCourse.getCategories());
    }

    public void updateCourse(){

        System.out.println("Updating :" + currentCourse);

        System.out.println("! Leave blank to keep current value !");
        System.out.println("Current title : " + currentCourse.getTitle());
        System.out.print("New title : ");
        String newTitle = sc.nextLine().trim();
        if(newTitle.isEmpty()){
            newTitle = currentCourse.getTitle();
        }

        System.out.println("Current description : " + currentCourse.getDescription());
        System.out.print("New Description : " );
        String newDescription = sc.nextLine().trim();
        if(newDescription.isEmpty()){
            newDescription = currentCourse.getDescription();
        }

        System.out.println("Current price : " + currentCourse.getPrice());
        double newPrice = currentCourse.getPrice();
        while(true){
            System.out.print("New price (0 for free) : ");
            String priceStr = sc.nextLine().trim();
            if(priceStr.isEmpty()){
                break;
            }
            if(Validator.isValidPrice(priceStr)){
                newPrice = Double.parseDouble(priceStr);
                break;
            }
            System.out.println("Enter a valid price");
        }

        Set<String> categories = new HashSet<>(currentCourse.getCategories());
        System.out.println("Current categories : " + categories);
        System.out.println("1. Keep");
        System.out.println("2. Add categories");
        System.out.println("3. Remove categories");
        System.out.println("4. Replace all");
        System.out.print("Choose option: ");

        switch(sc.nextLine().trim()){
            case "1":
                break;
            case "2":
                System.out.print("Enter categories to add (comma separated) :");
                String addCategories = sc.nextLine().trim();
                if(!addCategories.isEmpty()){
                    for(String category : addCategories.split(",")){
                        categories.add(category.trim());
                    }
                }
                break;
            case "3":
                System.out.print("Enter categories to remove (comma separated) : ");
                String removeStr = sc.nextLine().trim();
                if(!removeStr.isEmpty()){
                    for(String category : removeStr.split(",")){
                        categories.remove(category.trim());
                    }
                }
                break;
            case "4":
                System.out.print("Enter new categories (comma separated) : ");
                String newCategoriesStr = sc.nextLine().trim();
                categories.clear();
                if(!newCategoriesStr.isEmpty()){
                    for(String category : newCategoriesStr.split(",")){
                        categories.add(category.trim());
                    }
                }
                break;
            default:
                System.out.println("Invalid option. Keeping existing categories. ");
        }

        boolean updated = courseService.updateCourse(currentCourse, newTitle, newDescription,newPrice, categories);

        if (updated){
            System.out.println("Course updated successfully.");
        }
    }

    public void deleteCourse(){

        boolean deleted = false ;

        while(true) {
            System.out.print("Are you sure? This will delete all lessons too. (y/n): ");
            String confirm = sc.nextLine().trim().toLowerCase();

            switch (confirm) {
                case "y":
                    deleted = courseService.deleteCourse(currentCourse);
                    break;
                case "n":
                    System.out.println("Cancelled");
                    break;
                default:
                    System.out.println("Wrong input.");
                    continue;
            }
            break;
        }
        if (deleted) {
            System.out.println("Course deleted.");
        }
    }

    public void manageLessons(){

        System.out.println("\n Managing Lessons");

    }
}