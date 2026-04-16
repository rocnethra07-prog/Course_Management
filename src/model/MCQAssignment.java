package model;

import java.util.ArrayList;
import java.util.List;

public class MCQAssignment extends Assignment{

    private List<MCQ> listOfMCQs ;

    public MCQAssignment(String title, List<MCQ> listOfMCQs){
        super(title);
        this.listOfMCQs = listOfMCQs != null ? listOfMCQs : new ArrayList<>();
    }

    public void doAssignment(){

    }

    public List<MCQ> getListOfMCQs(){
        return listOfMCQs;
    }

}
