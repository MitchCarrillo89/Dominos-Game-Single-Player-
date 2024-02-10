package dominosPackage;

import java.util.*;

public class Domino {

    //Declaration of the numbers on the domino's
    private int dominoLeftValue;
    private int dominoRightValue;

    //Declare the dots on the left and right side of a domino
    private int dotsOnDominoLeft = 0;
    private int dotsOnDominoRight = 0;

    public Domino(){
        this.dominoLeftValue = 0;
        this.dominoRightValue = 0;
    }

    //Print to console, the domino's left and right values
    //Give the feeling that the player is looking at a domino
    @Override
    public String toString(){
        return "["+dominoLeftValue+" | "+dominoRightValue+"]";
    }

    public Deque<Domino> getAllDominos(){

        Deque<Domino> tempList = new LinkedList<>();

        while(!(dotsOnDominoLeft >= 7 && dotsOnDominoRight >= 7)){
            for(dotsOnDominoLeft = 0 ;dotsOnDominoLeft <= dotsOnDominoRight; dotsOnDominoLeft++){

                Domino currentDomino = new Domino();

                currentDomino.dominoLeftValue = dotsOnDominoLeft;
                currentDomino.dominoRightValue = dotsOnDominoRight;

                tempList.add(currentDomino);
            }
            dotsOnDominoLeft++;
            dotsOnDominoRight++;
        }
        Collections.shuffle((List<Domino>) tempList);
        return tempList;
    }

    public void rotateDomino(){
        int temp = dominoLeftValue;
        dominoLeftValue = dominoRightValue;
        dominoRightValue = temp;
    }

    public int getDominoLeftValue(){
        return dominoLeftValue;
    }

    public int getDominoRightValue(){
        return dominoRightValue;
    }


}


