package model;

import java.util.ArrayList;
import java.util.List;

public class MCQAssignment extends Assignment{

    private List<MCQ> listOfMCQs ;

    public MCQAssignment(String title, List<MCQ> listOfMCQs){
        super(title);
        this.listOfMCQs = listOfMCQs != null ? listOfMCQs : new ArrayList<>();
    }

    public List<MCQ> getListOfMCQs(){
        return listOfMCQs;
    }

    public int evaluate(List<String> answers){

        int score = 0;
        for(int i = 0; i < listOfMCQs.size(); i++){
            if(listOfMCQs.get(i).checkAnswer(answers.get(i))){
                score++;
            }
        }
        return score;
    }

}
