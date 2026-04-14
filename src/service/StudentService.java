package service;

import dto.Course;
import repository.CourseRepo;

import java.util.List;

public class StudentService {

    private final CourseRepo courseRepo = new CourseRepo();

    public List<Course> getAllCourses(){
        return courseRepo.getCourses();
    }
}
