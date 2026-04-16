package controller;

import model.*;
import service.CourseService;
import service.LessonService;
import util.*;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CourseController {

    private final Course currentCourse ;
    private final CourseService courseService = new CourseService();
    private final LessonService lessonService = new LessonService();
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
                    boolean isDeleted = deleteCourse();
                    if(isDeleted){
                        back = true;
                    }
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
                        currentCourse.addCategory(category);
                    }
                }
                break;
            case "3":
                System.out.print("Enter categories to remove (comma separated) : ");
                String removeStr = sc.nextLine().trim();
                if(!removeStr.isEmpty()){
                    for(String category : removeStr.split(",")){
                        currentCourse.removeCategory(category);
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

    public boolean deleteCourse(){

        boolean deleted ;

        while(true) {
            System.out.print("Are you sure? This will delete all lessons too. (y/n): ");
            String confirm = sc.nextLine().trim().toLowerCase();

            switch (confirm) {
                case "y":
                    deleted = courseService.deleteCourse(currentCourse);
                    break;
                case "n":
                    System.out.println("Cancelled");
                    return false;
                default:
                    System.out.println("Wrong input.");
                    continue;
            }
            break;
        }
        if (deleted) {
            System.out.println("Course deleted.");
        }

        return deleted;
    }

    public void manageLessons(){

        boolean back = false;
        while(!back) {
            System.out.println("\n Managing Lessons");
            System.out.println("1. List Lessons");
            System.out.println("2. Add Lesson");
            System.out.println("3. Edit Lesson");
            System.out.println("4. Delete Lesson");
            System.out.println("5. Manage Resources");
            System.out.println("0. Back");

            System.out.print("Choose: ");
            switch (sc.nextLine().trim()) {
                case "1":
                    listLessons(currentCourse);
                    break;
                case "2":
                    addLesson(currentCourse);
                    break;
                case "3":
                    editLesson(currentCourse);
                    break;
                case "4":
                    deleteLesson(currentCourse);
                    break;
                case "5":
                    manageResourcesMenu(currentCourse);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }


    public void listLessons(Course course){
        System.out.println("Lessons in \""+ course.getTitle() + "\" :");
        Set<Lesson> lessonSet = lessonService.getLessons(course.getId());
        if(lessonSet.isEmpty()){
            System.out.println("No lessons in this course");
            return;
        }

        for (Lesson lesson : lessonSet) {
            System.out.println(lesson);
        }
    }

    public void addLesson(Course course){
        System.out.print("Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Content: ");
        String content = sc.nextLine().trim();

        lessonService.addLesson(currentCourse.getId(),title, content);

        System.out.println("Lesson added.");
    }

    public void deleteLesson(Course course){
        listLessons(course);
        System.out.print("Enter Lesson ID to delete : ");
        String lessonId = sc.nextLine().trim();

        boolean deleted = lessonService.deleteLesson(course.getId(), lessonId);

        if(deleted){
            System.out.println("Lesson deleted.");
        } else {
            System.out.println("Lesson not found.");
        }
    }

    public void editLesson(Course course){
        listLessons(course);

        System.out.print("Enter Lesson ID to delete : ");
        String lessonId = sc.nextLine().trim();

        Lesson lesson = lessonService.findLesson(currentCourse.getId() , lessonId);
        if(lesson == null){
            System.out.println("Lesson not found");
            return;
        }

        System.out.print("New title: ");
        String title = sc.nextLine();

        System.out.print("New content: ");
        String content = sc.nextLine();

        boolean updated = lessonService.updateLesson(course.getId(),lessonId,title,content);

        if(updated){
            System.out.println("Lesson updated.");
        }

    }

    public void manageResourcesMenu(Course course){

        listLessons(course);
        System.out.print("Enter lesson ID to manage resources : ");
        String lessonId = sc.nextLine().trim();

        Lesson lesson = lessonService.findLesson(course.getId(),lessonId);
        if(lesson == null){
            System.out.println("Lesson not found");
            return;
        }

        boolean back = false;
        while(!back){
            System.out.println("Manage resources of \"" + lesson.getTitle() + "\" : ");
            System.out.println("1. View resources");
            System.out.println("2. Open Resource");
            System.out.println("3. Add resource ");
            System.out.println("4. Remove resource");
            System.out.println("0. Back");

            System.out.print("Choose: ");
            switch(sc.nextLine().trim()){
                case "1":
                    viewResources(lesson);
                    break;
                case "2":
                    openResource(lesson);
                    break;
                case "3":
                    addResource(course.getId(), lesson);
                    break;
                case "4":
                    deleteResource(course.getId(), lesson);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }

    private void viewResources(Lesson lesson){
        Set<Resource> resources = lesson.getResourceList();

        if(resources == null || resources.isEmpty()){
            System.out.println("No resources in this lesson.");
            return;
        }

        for(Resource resource : resources){
            System.out.println(resource);
        }
    }

    private void openResource(Lesson lesson){

        viewResources(lesson);
        if(lesson.getResourceList().isEmpty()){
            return;
        }

        System.out.print("Enter Resource ID to open: ");
        String id = sc.nextLine().trim();

        for(Resource r : lesson.getResourceList()){
            if(r.getId().equals(id)){
                ResourceOpener.open(r.getUrl());
                return;
            }
        }

        System.out.println("Resource not found.");
    }

    private void addResource(String courseId, Lesson lesson){

        System.out.print("Enter Resource Type (VIDEO/PDF/LINK): ");
        String type = sc.nextLine().trim();

        String url;

        while(true){
            System.out.print("Enter URL: ");
            url = sc.nextLine().trim();

            boolean valid = switch(type.toUpperCase()){
                case "PDF" -> Validator.isValidPDF(url);
                case "VIDEO" -> Validator.isValidVideo(url);
                case "LINK" -> Validator.isValidLink(url);
                default -> false;
            };

            if(valid) break;

            System.out.println("Invalid " + type + " URL. Try again.");
        }

        boolean added = lessonService.addResource(courseId, lesson.getId(), url, type);

        if(added){
            System.out.println("Resource added.");
        } else {
            System.out.println("Failed to add resource.");
        }
    }

    private void deleteResource(String courseId, Lesson lesson){

        viewResources(lesson);

        System.out.print("Enter Resource ID to delete: ");
        String resourceId = sc.nextLine().trim();

        boolean deleted = lessonService.deleteResource(courseId, lesson.getId(), resourceId);

        if(deleted){
            System.out.println("Resource deleted.");
        } else {
            System.out.println("Resource not found.");
        }
    }

}