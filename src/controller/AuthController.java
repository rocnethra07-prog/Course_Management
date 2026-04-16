package controller;

import model.*;
import service.AuthService;
import util.Validator;

import java.util.Scanner;

public class AuthController {
    private final Scanner sc = new Scanner(System.in);
    private final AuthService authService = new AuthService();

    public User signup() {
        String name;
        while (true) {
            System.out.print("Name : ");
            name = sc.nextLine().trim();
            if (Validator.isValidName(name)) {
                break;
            }
            System.out.println("Name must be at least 3 characters. Try again");
        }

        String email;
        while (true) {
            System.out.print("Email : ");
            email = sc.nextLine().trim();
            if(Validator.isValidEmail(email)){
                break;
            }
            System.out.println("Invalid email format. Try again. ");
        }

        String password ;
        while(true){
            System.out.print("Password : ");
            password = sc.nextLine().trim();
            if(Validator.isValidPassword(password)){
                break;
            }
            System.out.println("Password must be at least 6 characters. ");
        }

        User user = authService.signup(name, email,password);

        if(user == null){
            System.out.println("User already exists. Try login. ");
            return null;
        }

        System.out.println("Signup successful! Welcome "+ user.getName());
        return user;

    }

    public User login() {
        String email;
        while (true) {
            System.out.print("Email : ");
            email = sc.nextLine().trim();

            if (Validator.isValidEmail(email)) break;
            System.out.println("Invalid email.");
        }

        String password;
        while (true) {
            System.out.print("Password : ");
            password = sc.nextLine().trim();

            if (Validator.isValidPassword(password)) break;
            System.out.println("Invalid password.");
        }

        User user = authService.login(email, password);

//        if(user == null){
//            System.out.println("Invalid credentials. ");
//        }
//        else{
//            System.out.println("Welcome back " + user.getName());
//        }

        if(user != null){
            System.out.println("Welcome back " + user.getName());
        }

        return user;
    }

}
