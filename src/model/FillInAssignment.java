package model;

import java.util.ArrayList;
import java.util.List;

public class FillInAssignment extends Assignment{

    private List<Fill> listOfFillUps ;

    public FillInAssignment(String title, List<Fill> listOfFillUps){
        super(title);
        this.listOfFillUps = listOfFillUps != null ? listOfFillUps : new ArrayList<>();
    }

    public void doAssignment(){

    }

    public List<Fill> getListOfFillUps(){
        return this.listOfFillUps;
    }
}
