package dto;

public class Enrollment {

    private User user;
    private Course course;

    private int currentLessonIndex;
    private boolean completed;

    public Enrollment(User user, Course course) {
        this.user = user;
        this.course = course;
        this.currentLessonIndex = 0;
        this.completed = false;
    }

    public User getUser() { return user; }
    public Course getCourse() { return course; }

    public int getCurrentLessonIndex() { return currentLessonIndex; }
    public void setCurrentLessonIndex(int index) {
        this.currentLessonIndex = index;
    }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}