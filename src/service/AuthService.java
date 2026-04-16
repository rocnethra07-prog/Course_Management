package service;

import model.*;
import repository.UserRepo;

import java.util.Scanner;

public class AuthService {

    private final UserRepo userRepo = new UserRepo();

    public User login(String email, String password) {
        User u = userRepo.findUserByEmail(email);
        if (u == null) {
            System.out.println("User not found, Please sign in");
            return null;
        }
        Scanner sc = new Scanner(System.in);

        int i=1;
        while(i<=3) {
            if(u.getPassword().equals(password)){
                break;
            }
            System.out.println("Wrong password. Try again");
            System.out.println("Password : ");
            password = sc.nextLine().trim();
            i++;
        }

        if(!u.getPassword().equals(password)){
            System.out.println("Invalid Credentials.");
            return null;
        }

        return u;
    }

    public User signup(String name, String email, String password) {
        User u = userRepo.findUserByEmail(email);

        if (u != null) {
            return null;
        }

        u = new User(name, email, password);
        boolean added = userRepo.addUser(u);

        if(added){
            return u;
        }
        else{
            return null;
        }
    }
}
