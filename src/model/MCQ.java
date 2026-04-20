package model;

import java.util.List;

public class MCQ {
    private String question;
    private List<String> choices;
    private int correctIndex;

    public MCQ(String question, List<String> choices, int correctIndex){
        this.choices = choices;
        this.question = question;
        this.correctIndex = correctIndex;
    }

    public void displayQuestion(){
        System.out.println(question);
        for(int i=0 ; i<choices.size() ; i++){
            System.out.println((i+1) + ". " + choices.get(i));
        }
    }

    public boolean checkAnswer(String input){
        try{
            int ans = Integer.parseInt(input) - 1;
            return ans == correctIndex;
        } catch(Exception e){
            return false;
        }
    }

}
