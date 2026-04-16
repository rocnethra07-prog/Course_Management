package model;

import util.IdGenerator;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Lesson {
    private String id;
    private String title;
    private String content;

    private Set<Resource> resourceList;

    public Lesson(String title, String content, Set<Resource> resourceList){
        this.id = IdGenerator.generateLessonID();
        this.content = content;
        this.title = title;
        this.resourceList = resourceList != null ? resourceList : new LinkedHashSet<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Set<Resource> getResourceList() {
        return resourceList;
    }

    public void setResourceList(Set<Resource> resourceList) {
        this.resourceList = resourceList;
    }

    public void addResource(Resource r){
        resourceList.add(r);
    }

    public boolean removeResource(String resourceId){
        return resourceList.removeIf(r -> r.getId().equals(resourceId));
    }

    public String getId(){
        return id;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Lesson lesson)) return false;
        return Objects.equals(id, lesson.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString(){
        return "[ ID: " + this.id + " | Title : " +this.title + " ]";
    }
}
