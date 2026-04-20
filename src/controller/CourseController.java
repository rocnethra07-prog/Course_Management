package controller;

import model.*;
import service.AssignmentService;
import service.CourseService;
import service.LessonService;
import util.*;

import java.util.*;

public class CourseController {

    private final Course currentCourse ;
    private final CourseService courseService = new CourseService();
    private final LessonService lessonService = new LessonService();
    private final AssignmentService assignmentService = new AssignmentService();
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
                case "5":
                    manageAssignments();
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
                        currentCourse.addCategory(category.trim());
                    }
                }
                break;
            case "3":
                System.out.print("Enter categories to remove (comma separated) : ");
                String removeStr = sc.nextLine().trim();
                if(!removeStr.isEmpty()){
                    for(String category : removeStr.split(",")){
                        currentCourse.removeCategory(category.trim());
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

        System.out.print("Enter Lesson ID to edit : ");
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



    public void manageAssignments(){
        System.out.println("\nManaging Assignments of " + currentCourse.getTitle());
        boolean back = false;

        while(!back){
            System.out.println("\nAssignment Menu");
            System.out.println("1. List Assignments");
            System.out.println("2. Add Assignment");
            System.out.println("3. Remove Assignment");
            System.out.println("0. Back");

            System.out.print("Choose: ");
            switch (sc.nextLine().trim()){
                case "1":
                    listAssignments(currentCourse);
                    break;
                case "2":
                    addAssignment(currentCourse);
                    break;
                case "3":
                    removeAssignment(currentCourse);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }

    public void listAssignments(Course course){
        Set<Assignment> assignmentSet = assignmentService.getAssignments(course.getId());

        if(assignmentSet.isEmpty()){
            System.out.println("No assignments in this course");
            return;
        }

        for(Assignment a : assignmentSet){
            System.out.println(a);
        }
    }

    public void addAssignment(Course course){
        System.out.print("Title: ");
        String title = sc.nextLine().trim();

        while(true) {
            System.out.print("Choose type :");
            System.out.println("1. MCQ");
            System.out.println("2. Fill In The Blanks");
            System.out.println("3. True or False");

            Assignment assignment = null;

            switch (sc.nextLine().trim()) {
                case "1":
                    assignment = createMCQAssignment(title);
                    break;
                case "2":
                    assignment = createFillUpAssignment(title);
                    break;
                case "3":
                    assignment = createTrueOrFalseAssignment(title);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    continue;
            }
            assignmentService.addAssignment(course.getId(), assignment);
            System.out.println("Assignment added.");
            break;
        }
    }

    private Assignment createMCQAssignment(String title){
        List<MCQ> mcqs = new ArrayList<>();

        while(true){

            String question;
            while(true) {
                System.out.println("Enter question: ");
                 question = sc.nextLine().trim();
                 if(!question.isEmpty()){
                     break;
                 }
                System.out.println("Question cannot be blank");
            }


            List<String> options = new ArrayList<>();
            System.out.println("Enter options");

            while(options.size() < 4){
                System.out.print("Option " + (options.size()+1) + " :");
                String option = sc.nextLine().trim();

                if(option.isEmpty()){
                    System.out.println("Option cannot be blank");
                    continue;
                }
                if(options.contains(option)){
                    System.out.println("Duplicate option. Try again.");
                    continue;
                }
                options.add(option);
            }

            int correctIndex ;

            while(true) {
                System.out.println("Enter correct choice index (1-4): ");
                String indexStr = sc.nextLine().trim();
                try{
                    int indexInt = Integer.parseInt(indexStr);
                    if(indexInt >= 1 && indexInt <=4){
                        correctIndex = indexInt - 1;
                        break;
                    }
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid input.");
                }
            }

            mcqs.add(new MCQ(question,options,correctIndex));

            while(true){
                System.out.print("Add another question? (y/n): ");
                String input = sc.nextLine().trim();

                if(input.equalsIgnoreCase("y")){
                    break;
                }
                else if(input.equalsIgnoreCase("n")){
                    return new MCQAssignment(title, mcqs);
                }
                else{
                    System.out.println("Invalid input. Please enter 'y' or 'n'.");
                }
            }
        }
    }

    private Assignment createFillUpAssignment(String title){
        List<Fill> fillUps = new ArrayList<>();

        while(true){

            String question;
            while (true){
                System.out.println("Enter question (must contain ____): ");
                question = sc.nextLine().trim();
                if(question.isEmpty()){
                    System.out.println("Question cannot be blank");
                    continue;
                }
                if(!question.contains("____")){
                    System.out.println("Question must contain '____' for the blank");
                    continue;
                }
                if(question.indexOf("____") != question.lastIndexOf("____")){
                    System.out.println("Only one blank allowed.");
                    continue;
                }

                break;
            }
            String answer;
            while(true) {
                System.out.println("Enter answer: ");
                answer = sc.nextLine().trim();
                if(answer.isEmpty()){
                    System.out.println("Answer cannot be blank");
                    continue;
                }
                break;
            }

            fillUps.add(new Fill(question, answer));

            while(true){
                System.out.println("Add another question? (y/n)");
                String input = sc.nextLine().trim();
                if(input.equalsIgnoreCase("y")){
                    break;
                }
                else if(input.equalsIgnoreCase("n")){
                    return new FillInAssignment(title, fillUps);
                }
                else {
                    System.out.println("Invalid input. Please enter 'y' or 'n'.");
                }
            }

        }
    }


    private Assignment createTrueOrFalseAssignment(String title){
        List<TrueOrFalse> trueOrFalses = new ArrayList<>();
        while(true){
            String question ;
            while(true){
                System.out.println("Enter question: ");
                question = sc.nextLine().trim();

                if(question.isEmpty()){
                    System.out.println("Question cannot be blank. Enter valid question");
                    continue;
                }

                break;
            }

            boolean answer;

            while (true){
                System.out.println("Enter answer (true/false): ");
                String answerStr = sc.nextLine().trim().toLowerCase();

                if (answerStr.equals("true")){
                    answer = true;
                    break;
                }

                else if(answerStr.equals("false")){
                    answer = false;
                    break;
                }

                else{
                    System.out.println("Invalid answer. Enter true or false");
                }

            }

            trueOrFalses.add(new TrueOrFalse(question,answer));

            while(true){
                System.out.println("Add another question? (y/n)");
                String input = sc.nextLine().trim();
                if(input.equalsIgnoreCase("y")){
                    break;
                }
                else if(input.equalsIgnoreCase("n")){
                    return new TrueOrFalseAssignment(title, trueOrFalses);
                }
                else {
                    System.out.println("Invalid input. Please enter 'y' or 'n'.");
                }
            }
        }

    }

    private void removeAssignment(Course course){
        listAssignments(course);

        System.out.print("Enter Assignment ID to delete: ");
        String assignmentId = sc.nextLine().trim();

        if(assignmentId.isEmpty()){
            System.out.println("Invalid assignment ID");
            return;
        }

        boolean deleted = assignmentService.deleteAssignment(course.getId(),assignmentId);

        if(deleted){
            System.out.println("Assignment deleted successfully. ");
        }
        else{
            System.out.println("Assignment not found");
        }
    }

}