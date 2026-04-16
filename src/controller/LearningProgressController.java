package controller;

import model.*;
import service.LessonService;
import util.ResourceOpener;

import java.util.Scanner;
import java.util.Set;

public class LearningProgressController {
    private final Enrollment enrollment ;
    private final LessonService lessonService = new LessonService();
    private final Scanner sc = new Scanner(System.in);

    public LearningProgressController(Enrollment enrollment){
        this.enrollment = enrollment;
    }

    public void start(){
        boolean back = false;
        while(!back){
            System.out.println("\n--- Course Menu ---");
            System.out.println("1. Open Lessons");
            System.out.println("2. Open Assignments");
            System.out.println("3. Show Progress");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            switch (sc.nextLine().trim()){
                case "1":
                    openLessons();
                    break;
                case "2":
//                    openAssignments();
                    break;
                case "3":
//                    showProgress();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void openLessons(){
        System.out.println("\n- Lessons : ");
        Course course = enrollment.getCourse();

        Set<Lesson> lessonSet = lessonService.getLessons(course.getId());

        if(lessonSet.isEmpty()){
            System.out.println("No lessons in this course");
            return;
        }

        boolean back = false;
        while(!back){
            System.out.println("\n----- Lessons -----");
            for(Lesson lesson : lessonSet){
                boolean completed = enrollment.getLessonProgress().isCompleted(lesson);
                String status = completed ? " Completed " : " Yet to Complete ";
                System.out.println(lesson + " " + status);
            }

            System.out.println("1. Open Lesson");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            switch (sc.nextLine().trim()){
                case "1":
                    System.out.print("Enter Lesson ID to open : ");
                    String lessonId = sc.nextLine().trim();
                    Lesson selected = lessonService.findLesson(course.getId(), lessonId);
                    if(selected == null){
                        System.out.println("Invalid lesson ID.");
                        continue;
                    }
                    openSingleLesson(selected);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void openSingleLesson(Lesson lesson){
        System.out.println(lesson.getTitle());
        System.out.println("Content:\n" + lesson.getContent());

        if(lesson.getResourceList().isEmpty()){
            System.out.println("\n- No Resources - ");

        }

        else{
            for(Resource r : lesson.getResourceList()){
                System.out.println(r);

            }
        }

        boolean back = false;
        while(!back){
            System.out.println("1. Open Resource ");
            System.out.println("2. Mark as complete");
            System.out.println("0. Back");

            System.out.print("Choose:");
            switch (sc.nextLine().trim()){
                case "1":
                    openResource(lesson);
                    break;
                case "2":
                    enrollment.getLessonProgress().markCompleted(lesson);
                    System.out.println("Lesson marked as complete");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        }
    }

    private void openResource(Lesson lesson){
        if(lesson.getResourceList().isEmpty()){
            System.out.println("No resources.");
            return;
        }

        System.out.print("Enter Resource ID: ");
        String id = sc.nextLine().trim();

        for(Resource r : lesson.getResourceList()){
            if(r.getId().equals(id)){
                try {
                    ResourceOpener.open(r.getUrl());
                    return;
                }
                catch (Exception e){
                    return;
                }
            }
        }

        System.out.println("Resource not found.");
    }
}
