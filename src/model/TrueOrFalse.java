package model;

public class TrueOrFalse {
    private String question;
    private boolean answer;

    public TrueOrFalse(String question, boolean answer){
        this.question = question;
        this.answer = answer;
    }

    public void displayQuestion(){
        System.out.println(question + "(true/false): ");
    }

    public boolean checkAnswer(String answerString){
        try{
            Boolean answerBoolean = Boolean.parseBoolean(answerString);
            return answerBoolean == this.answer;
        }
        catch (RuntimeException e) {
            return false;
        }
    }
}
