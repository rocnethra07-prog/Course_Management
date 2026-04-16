package repository;

import model.Enrollment;
import model.Course;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepo {
    private static final List<Enrollment> enrollments = new ArrayList<>();

    public boolean addEnrollment(Enrollment e){
        return enrollments.add(e);
    }

    public boolean exists(User user, Course course){
        return enrollments.stream().anyMatch(e -> e.getUser().equals(user) && e.getCourse().equals(course));
    }

    public Enrollment find(User u, Course c){
        return enrollments.stream()
                .filter(e -> e.getCourse().equals(c) && e.getUser().equals(u))
                .findFirst().orElse(null);
    }

    public List<Enrollment> findByUser(User user){
        return enrollments.stream()
                .filter(e -> e.getUser().equals(user))
                .toList();
    }

}
