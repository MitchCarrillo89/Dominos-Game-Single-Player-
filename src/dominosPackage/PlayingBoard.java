package dominosPackage;

import java.util.*;
public class PlayingBoard {

    // Create a deque that has all the dominos that have been played
    // by the Human Player and Computer Player
    public static Deque<Domino> visualPlayingBoard = new LinkedList<>();

    @Override
    public String toString() {
        return ""+visualPlayingBoard;
    }

    // This method will take the visualPlayingBoard deque and print out
    // the dominos and stagger them in the way that was told to happen.
    public static void printPlayingBoardAsDominoes(){

        // Print an empty line to separate previous output
        System.out.println();

        // Initialize strings to represent top and bottom rows of printed dominoes
        String topDoms = "";
        String bottomDoms = "  ";

        // Create an ArrayList to temporarily store the dominoes from visualPlayingBoard
        ArrayList<Domino> tempArrayOfDoms = new ArrayList<>();

        // Copy dominoes from visualPlayingBoard deque to tempArrayOfDoms ArrayList
        for(Domino x: visualPlayingBoard){
            tempArrayOfDoms.add(x);
        }

        // Build the top row of printed dominoes
        for(int i = 0; i < tempArrayOfDoms.size()-1; i++){
            // Remove the domino at index i from tempArrayOfDoms and append its string representation to topDoms
            topDoms = topDoms + tempArrayOfDoms.remove(i);
        }

        // Build the bottom row of printed dominoes
        for(Domino q : tempArrayOfDoms){
            // Append the string representation of each remaining domino to bottomDoms
            bottomDoms = bottomDoms + q;
        }

        // Print the constructed top and bottom rows of dominoes
        System.out.println(topDoms);
        System.out.println(bottomDoms);
    }

    /**
     * Checks if rotating a domino to the right is a valid move on the playing board.
     * @param isValidDomino The domino to be validated.
     * @return True if rotating the domino to the right is valid, false otherwise.
     */
    public boolean getCheckIfRightRotateDominoIsValid(Domino isValidDomino){
        // Check if the playing board is empty.
        if(this.visualPlayingBoard.isEmpty()){
            // If the board is empty, any move is valid since it's the first move.
            return true;
        }

        // Get the value of the right side of the last domino on the playing board.
        int valueOfDominoOnRightSide = this.visualPlayingBoard.getLast().getDominoRightValue();

        // Check if the value of the right side of the last domino on the board matches the left side of the provided domino,
        // or if the left side of the provided domino is 0 (which means it can match any value),
        // or if the value of the right side of the last domino on the board is 0.
        // If any of these conditions are true, rotating the domino to the right is a valid move.
        if(valueOfDominoOnRightSide == isValidDomino.getDominoLeftValue() || isValidDomino.getDominoLeftValue() == 0 ||
                valueOfDominoOnRightSide == 0){
            return true;
        } else {
            // If none of the above conditions are true, rotating the domino to the right is not a valid move.
            return false;
        }
    }

    /**
     * Checks if rotating a domino to the left (counterclockwise) is a valid move on the playing board.
     * @param isValidDomino The domino to be validated.
     * @return True if rotating the domino to the left is valid, false otherwise.
     */
    public boolean getCheckIfLeftRotateDominoIsValid(Domino isValidDomino){
        // Check if the playing board is empty.
        if(visualPlayingBoard.isEmpty()){
            // If the board is empty, any move is valid since it's the first move.
            return true;
        }

        // Get the value of the left side of the first domino on the playing board.
        int valueOfDominoOnLeftSide = visualPlayingBoard.getFirst().getDominoLeftValue();

        // Check if the value of the left side of the first domino on the board matches the right side of the provided domino,
        // or if the right side of the provided domino is 0 (which means it can match any value),
        // or if the value of the left side of the first domino on the board is 0.
        // If any of these conditions are true, rotating the domino to the left is a valid move.
        if(valueOfDominoOnLeftSide == isValidDomino.getDominoRightValue() ||
                //valueOfDominoOnLeftSide == isValidDomino.getDominoLeftValue() ||
                isValidDomino.getDominoRightValue() == 0 ||
                valueOfDominoOnLeftSide == 0){
            return true;
        } else {
            // If none of the above conditions are true, rotating the domino to the left is not a valid move.
            return false;
        }
    }

    /**
     * Checks if placing a domino on the playing board is a valid move.
     * @param isValidDomino The domino to be validated.
     * @return True if placing the domino on the board is valid, false otherwise.
     */
    public boolean getCheckForValidMove(Domino isValidDomino) {
        // Check if the playing board is empty.
        if (this.visualPlayingBoard.isEmpty()) {
            // If the board is empty, any move is valid since it's the first move.
            return true;
        }

        // Get the value of the left side of the first domino on the playing board.
        int valueOfDominoOnLeftSide = this.visualPlayingBoard.getFirst().getDominoLeftValue();
        // Get the value of the right side of the last domino on the playing board.
        int valueOfDominoOnRightSide = this.visualPlayingBoard.getLast().getDominoRightValue();

        // Check if the value of the left side of the first domino on the board matches
        // the right side or the left side of the provided domino,
        // or if the value of the right side of the last domino on the board is 0 (which means it can match any value),
        // or if the left side of the provided domino is 0.
        // If any of these conditions are true, placing the domino on the board is a valid move.
        if (valueOfDominoOnLeftSide == isValidDomino.getDominoRightValue() ||
                valueOfDominoOnLeftSide == isValidDomino.getDominoLeftValue() ||
                valueOfDominoOnLeftSide == 0 ||
                isValidDomino.getDominoRightValue() == 0) {
            return true;
        } else if(valueOfDominoOnRightSide == isValidDomino.getDominoLeftValue() ||
                valueOfDominoOnRightSide == isValidDomino.getDominoRightValue() ||
                valueOfDominoOnRightSide == 0 ||
                isValidDomino.getDominoLeftValue() == 0){
            return true;
        } else {
            // If none of the above conditions are true, placing the domino on the board is not a valid move.
            return false;
        }
    }

    /**
     * Checks if the human player has any valid move.
     * @param human The human player.
     * @return True if the human player has at least one valid move, false otherwise.
     */
    public boolean getCheckIfHumanPlayerHasAnyValidMove(Player human) {
        // Iterate over the dominos in the human player's tray.
        for (Domino dom : human.humanTray) {
            // Check if the current domino is a valid move.
            if (getCheckForValidMove(dom)) {
                // If a valid move is found, return true.
                return true;
            }
        }
        // If no valid move is found after iterating over all dominos, return false.
        return false;
    }

    /**
     * Checks if the computer player has any valid move.
     * @param computer The computer player.
     * @return True if the computer player has at least one valid move, false otherwise.
     */
    public boolean getCheckIfComputerPlayerHasAnyValidMove(Player computer) {
        // Iterate over the dominos in the computer player's tray.
        for (Domino dom : computer.computerTray) {
            // Check if the current domino is a valid move.
            if (getCheckForValidMove(dom)) {
                // If a valid move is found, return true.
                return true;
            }
        }
        // If no valid move is found after iterating over all dominos, return false.
        return false;
    }
}
