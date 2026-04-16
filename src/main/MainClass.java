package main;

import controller.AuthController;
import controller.InstructorController;
import controller.StudentController;
import model.User;

import java.util.Scanner;

public class MainClass {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        AuthController authController = new AuthController();

        boolean running = true;

        while(running){
            System.out.println("\n--- Course Management System ---");
            System.out.println("1. Register");
            System.out.println("2. Log In");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            switch(sc.nextLine().trim()){
                case "1":
                    User u = authController.signup();
                    if(u != null){
                        chooseModeAndStart(u);
                    }
                    break;
                case "2":
                    User newUser =authController.login();
                    if(newUser != null){
                        chooseModeAndStart(newUser);
                    }
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public static void chooseModeAndStart(User user) {
        boolean sessionRunning = true;
        while (sessionRunning) {
            System.out.println("\n--- Choose Mode ---");
            System.out.println("Hello, " + user.getName() + "!");
            System.out.println("1. Student Mode");
            System.out.println("2. Instructor Mode");
            System.out.println("0. Logout");
            System.out.print("Choose: ");

            switch (sc.nextLine().trim()) {
                case "1":
                    new StudentController(user).start();
                    break;
                case "2":
                    new InstructorController(user).start();
                    break;
                case "0":
                    sessionRunning = false;
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
