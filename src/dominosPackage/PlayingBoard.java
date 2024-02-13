package dominosPackage;

import java.util.*;
public class PlayingBoard {

    //Create a deque that has all the dominos that have been played
    //by the Human Player and Computer Player
    public static Deque<Domino> visualPlayingBoard = new LinkedList<>();

    //This method will take the visualPlayingBoard deque and print out
    //the dominos and stagger them in the way that was told to happen.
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
}
