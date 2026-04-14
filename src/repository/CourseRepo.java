package repository;

import dto.Course;
import dto.User;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CourseRepo {
    private static final List<Course> courses = new ArrayList<>();

    public void addCourse(Course course){
        courses.add(course);
    }

    public List<Course> getCourses(){
        return courses;
    }


    public Course findCourseById(String id){
        for(Course c : courses){
            if(c.getId().equals(id)){
                return c;
            }
        }
        return null;
    }

    public List<Course> findCoursesByInstructor(User u){
        return courses.stream().filter(course -> course.getInstructor().equals(u)).collect(Collectors.toList());
    }

    public boolean deleteCourseInRepo(Course c){
        return courses.removeIf(course -> c.equals(course));
    }

}
