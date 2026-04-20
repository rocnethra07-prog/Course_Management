package repository;

import model.Lesson;

import java.util.*;

public class LessonRepo {
    private static final Map<String, LinkedHashSet<Lesson>> lessonsStorage = new HashMap<>();

    public Set<Lesson> getLessonsByCourseId(String id){
        return lessonsStorage.getOrDefault(id, new LinkedHashSet<>());
    }

    public void addLesson(String courseId, Lesson lesson){
        lessonsStorage
                .computeIfAbsent(courseId, k -> new LinkedHashSet<>())
                .add(lesson);
    }

    public boolean deleteLesson(String courseId, String lessonId){
        Set<Lesson> lessons = lessonsStorage.get(courseId);
        if(lessons.isEmpty()) {
            return false;
        }

        return lessons.removeIf(l -> l.getId().equals(lessonId));
    }

    public Lesson findLesson(String courseId, String lessonId){
        Set<Lesson> lessons = lessonsStorage.get(courseId);

        if(lessons == null){
            return null;
        }

        for(Lesson l : lessons){
            if(l.getId().equals(lessonId)){
                return l;
            }
        }
        return null;
    }

    public boolean updateLesson(String courseId, String lessonId, String title, String content){
        Lesson lesson = findLesson(courseId,lessonId);
        lesson.setContent(content);
        lesson.setTitle(title);
        return true;
    }
}
