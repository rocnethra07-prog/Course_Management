package service;

import dto.*;
import repository.UserRepo;

public class AuthService {

    private final UserRepo userRepo = new UserRepo();

    public User login(String email, String password) {
        User u = userRepo.findUserByEmail(email);
        if (u == null) {
            System.out.println("User not found, Please sign in");
            return null;
        }

        if (!u.getPassword().equals(password)) {
            System.out.println("Wrong password.");
            return null;
        }
        return u;
    }

    public User signup(String name, String email, String password) {
        User u = userRepo.findUserByEmail(email);

        if (u != null) {
            System.out.println("User already exists. Try log in");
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
