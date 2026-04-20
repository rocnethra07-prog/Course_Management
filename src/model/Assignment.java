package model;

import util.IdGenerator;

import java.util.List;

public abstract class Assignment {
    private String id;
    private String title;

    public Assignment(String title){
        this.title = title;
        this.id = IdGenerator.generateAssignmentID();
    }

    public abstract int evaluate(List<String> answers);

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String toString(){
        return "[ ID : "+ id + " | Title : " + this.title + " ]";
    }
}
