package service;

import dto.Course;
import dto.Enrollment;
import dto.User;
import repository.CourseRepo;
import repository.EnrollmentRepo;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StudentService {

    private static final CourseRepo courseRepo = new CourseRepo();
    private static final EnrollmentRepo enrollmentRepo = new EnrollmentRepo();

    public List<Course> getAllCourses(){
        return courseRepo.getCourses();
    }

    public boolean isEnrolled(Course course, User user){
        return enrollmentRepo.exists(user, course);
    }

    public boolean isInstructor(Course course, User user){
        return user.equals(course.getInstructor());
    }

    public List<Course> getEnrolledCourses(User user){
        return enrollmentRepo.findByUser(user)
                .stream()
                .map(e -> e.getCourse())
                .toList();
    }
//
//    public List<Course> getEnrolled(User user){
//        return getAllCourses().stream()
//                .filter(course -> isEnrolled(course, user)).toList();
//    }

    public List<Course> getEnrollableCourses(User user){
        return getAllCourses().stream().filter(course -> !isEnrolled(course, user) && !isInstructor(course, user)).toList();
    }

    public Course getCourseById(String id){
        return courseRepo.findCourseById(id);
    }

    public boolean enrollInCourse(Course course, User user){
        if(isInstructor(course, user)){
            return false;
        }

        if(isEnrolled(course, user)){
            return false;
        }

        return enrollmentRepo.addEnrollment(new Enrollment(user, course));
    }

    public List<Course> searchByCategory(String category){
        return courseRepo.findCoursesByCategory(category.toLowerCase());
    }

    public List<Course> searchByMaxPrice(double price){
        return courseRepo.findCoursesByMaxPrice(price);
    }


    public List<Course> searchByCategoryAndPrice(String category, double maxPrice) {
        return courseRepo.findCoursesByCategoryAndPrice(category, maxPrice);
    }
}
