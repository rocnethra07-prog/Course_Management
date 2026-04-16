package repository;

import model.Course;
import model.User;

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

    public List<Course> findCoursesByCategory(String category){
        return courses.stream()
                .filter(course -> course.getCategories().stream()
                        .anyMatch(cat -> cat.toLowerCase().contains(category)))
                .toList();
    }

    public List<Course> findCoursesByMaxPrice(double maxPrice){
            return courses.stream()
                    .filter(course -> course.getPrice() <= maxPrice)
            .toList();
    }

    public List<Course> findCoursesByCategoryAndPrice(String category, double maxPrice) {
        return courses.stream()
                .filter(course -> course.getCategories().stream()
                        .anyMatch(cat -> cat.toLowerCase().contains(category)))
                .filter(course -> course.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

}
