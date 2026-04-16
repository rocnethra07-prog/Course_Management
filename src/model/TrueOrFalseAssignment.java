package model;

import java.util.ArrayList;
import java.util.List;

public class TrueOrFalseAssignment extends Assignment{

    private List<TrueOrFalse> listOfTrueOrFalse;

    public TrueOrFalseAssignment(String title, List<TrueOrFalse> trueOrFalses){
        super(title);
        this.listOfTrueOrFalse = trueOrFalses != null ? trueOrFalses : new ArrayList<>();
    }

    public void doAssignment() {

    }
}
