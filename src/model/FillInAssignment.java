package model;

import java.util.ArrayList;
import java.util.List;

public class FillInAssignment extends Assignment{

    private List<Fill> listOfFillUps ;

    public FillInAssignment(String title, List<Fill> listOfFillUps){
        super(title);
        this.listOfFillUps = listOfFillUps != null ? listOfFillUps : new ArrayList<>();
    }

    public int evaluate(List<String> answers){
        int score = 0;
        for(int i=0 ; i<listOfFillUps.size() ; i++){
            if(listOfFillUps.get(i).checkAnswer(answers.get(i))){
                score++;
            }
        }
        return score;
    }

    public List<Fill> getListOfFillUps(){
        return this.listOfFillUps;
    }
}
