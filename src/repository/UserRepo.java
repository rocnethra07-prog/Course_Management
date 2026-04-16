package repository;

import model.User;
import java.util.*;

public class UserRepo {
    private final static Set<User> users = new HashSet<>();

    public boolean addUser(User user){
        return users.add(user);
    }

    public Set<User> getUsers() {
        return users;
    }

    public User findUserByEmail(String email){
        for(User u : users){
            if(u.getEmail().equals(email)){
                return u;
            }
        }
        return null;
    }

    public User findUserById(String id){
        for(User u : users){
            if(u.getId().equals(id)){
                return u;
            }
        }
        return null;
    }
}
