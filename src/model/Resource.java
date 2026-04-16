package model;

import util.IdGenerator;

import java.util.Objects;

public class Resource {
    private String id;
//    private String title;
    private String url;
    private String type;

    public Resource(String url, String type){
        this.url = url;
        this.type=type;
        this.id = IdGenerator.generateResourceID();
    }

    public String getId(){
        return id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Resource resource)) return false;
        return Objects.equals(id, resource.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String toString(){
        return id + " [" + type + "] -> " + url;
    }

}
