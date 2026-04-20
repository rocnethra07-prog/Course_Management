package model;

public class Fill {
    private String question;
    private String answer;

    public Fill(String question, String answer){
        this.answer = answer;
        this.question = question;
    }

    public void displayQuestion(){
        System.out.println(question + "(fill in the blank): ");
    }

    public boolean checkAnswer(String answerInput){
        return this.answer.equals(answerInput);
    }
}