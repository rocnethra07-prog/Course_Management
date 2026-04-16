package model;

public class Enrollment {

    private User user;
    private Course course;
    private LessonProgress lessonProgress ;

    public Enrollment(User user, Course course) {
        this.user = user;
        this.course = course;
        this.lessonProgress = new LessonProgress();
    }

    public User getUser() { return user; }
    public Course getCourse() { return course; }

    public LessonProgress getLessonProgress() {
        return lessonProgress;
    }

}