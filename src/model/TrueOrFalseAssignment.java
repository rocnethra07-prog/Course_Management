package model;

import java.util.ArrayList;
import java.util.List;

public class TrueOrFalseAssignment extends Assignment{

    private List<TrueOrFalse> listOfTrueOrFalse;

    public TrueOrFalseAssignment(String title, List<TrueOrFalse> trueOrFalses){
        super(title);
        this.listOfTrueOrFalse = trueOrFalses != null ? trueOrFalses : new ArrayList<>();
    }

    public int evaluate(List<String> answers) {
        int score = 0;
        for(int i=0; i<listOfTrueOrFalse.size() ; i++){
            if(listOfTrueOrFalse.get(i).checkAnswer(answers.get(i))){
                score++;
            }
        }
        return score;
    }
}
