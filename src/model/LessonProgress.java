package model;

import java.util.HashSet;
import java.util.Set;

public class LessonProgress {
    private Set<Lesson> completedLessons = new HashSet<>();

    public void markCompleted(Lesson lesson){
        completedLessons.add(lesson);
    }

    public boolean isCompleted(Lesson lesson){
        return completedLessons.contains(lesson);
    }

    public int getCompletedCount(){
        return completedLessons.size();
    }

    public Set<Lesson> getCompletedLessons(){
        return completedLessons;
    }

}
