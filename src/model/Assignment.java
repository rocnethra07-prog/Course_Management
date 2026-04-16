package model;

import util.IdGenerator;

public abstract class Assignment {
    private String id;
    private String title;

    public Assignment(String title){
        this.title = title;
        this.id = IdGenerator.generateAssignmentID();
    }

    public abstract void doAssignment();

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

}
