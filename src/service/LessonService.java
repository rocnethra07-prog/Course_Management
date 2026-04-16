package service;

import model.Lesson;
import model.Resource;
import repository.LessonRepo;

import java.util.Set;

public class LessonService {

    private static final LessonRepo lessonRepo = new LessonRepo();

    public Set<Lesson> getLessons(String courseId){
        return lessonRepo.getLessonsByCourseId(courseId);
    }

    public void addLesson(String courseId, String title, String content){
        Lesson newLesson = new Lesson(title, content, null);
        lessonRepo.addLesson(courseId, newLesson);
    }

    public boolean deleteLesson(String courseId, String lessonId){
        return lessonRepo.deleteLesson(courseId, lessonId);
    }

    public Lesson findLesson(String courseId, String lessonId){
        return lessonRepo.findLesson(courseId, lessonId);
    }

    public boolean updateLesson(String courseId, String lessonId, String title, String content){
        return lessonRepo.updateLesson(courseId, lessonId, title, content);
    }

    public boolean addResource(String courseId, String lessonId, String resourceURL,String resourceType ){
        Lesson lesson = findLesson(courseId, lessonId);
        if(lesson == null){
            return false;
        }

        lesson.addResource(new Resource(resourceURL, resourceType));
        return true;
    }

    public boolean deleteResource(String courseId, String lessonId, String resourceId){
        Lesson lesson = findLesson(courseId, lessonId);
        if(lesson == null){
            return false;
        }

        return lesson.removeResource(resourceId);
    }

}
