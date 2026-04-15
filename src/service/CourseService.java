package service;

import dto.Course;
import dto.Lesson;
import repository.CourseRepo;
import repository.LessonRepo;

import java.util.List;
import java.util.Set;

public class CourseService {

    private static CourseRepo courseRepo = new CourseRepo();
    public boolean deleteCourse(Course course){
        return courseRepo.deleteCourseInRepo(course);
    }

    public boolean updateCourse(Course course, String title, String description, double price, Set<String> categories){
        course.setTitle(title);
        course.setDescription(description);
        course.setPrice(price);
        course.setCategories(categories);
        return true;
    }

}
