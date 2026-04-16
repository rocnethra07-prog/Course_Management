package service;
import java.util.*;
import model.User;
import model.Course;
import repository.CourseRepo;

public class InstructorService {

    private final CourseRepo courseRepo = new CourseRepo();

    public Course createCourse(String title, String description, Set<String> categories, double price, User instructor){
        Course course = new Course(title, description,categories, price,instructor);
        courseRepo.addCourse(course);
        return course;
    }

    public List<Course> getMyCourses(User instructor){
        return courseRepo.findCoursesByInstructor(instructor);
    }

    public Course getCourseById(String id){
        return courseRepo.findCourseById(id);
    }

}
