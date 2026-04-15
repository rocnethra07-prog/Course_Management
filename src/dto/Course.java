package dto;

import util.IdGenerator;

import java.util.HashSet;
import java.util.Set;

public class Course {
    private String id;
    private String title;
    private String description;
    private double price;
    private User instructor;
//    private Set<User> students;
    private Set<String> categories;

    public Course(String title, String description, Set<String> categories,double price, User u){
        this.title = title;
        this.description = description;
        this.instructor = u;
        this.price = price;
//        this.students = new HashSet<>();
        this.categories= categories;
        this.id = IdGenerator.generateCourseID();
    }

    public void setCategories(Set<String> categories) {
        this.categories = categories;
    }

    public String getTitle() {
        return title;
    }

    public Set<String> getCategories(){
        return categories;
    }

    public boolean addCategory(String newCategory){
        return this.categories.add(newCategory);
    }

    public boolean removeCategory(String category){
        return this.categories.remove(category);
    }

    public String getId(){
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public User getInstructor() {
        return instructor;
    }

    public void setInstructor(User instructor) {
        this.instructor = instructor;
    }

//    public Set<User> getStudents(){
//        return students;
//    }
//
//    public boolean addStudent(User u){
//        return this.students.add(u);
//    }
//
//    public boolean removeStudent(User u){
//        return this.students.remove(u);
//    }

    public String toString() {
        return "[ ID: " + id + " | Title: " + title + " | Price: "
                + (isFree() ? "Free" : "$" + String.format("%.2f", price)) ;
//                + " | Lessons: " + lessonIds.size() + " ]";
    }

    public boolean isFree(){
        return this.price == 0.0;
    }

}