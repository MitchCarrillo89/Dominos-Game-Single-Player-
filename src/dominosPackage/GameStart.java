package dominosPackage;

import java.util.Scanner;

public class GameStart {

    //private static BoneYard boneYard = new BoneYard();

    static Boolean computerMadeMove = false;
    static int currentBoneYardCount = 14;

    public static void main(String[] args){

        //Is it the human players turn?
        boolean humanPlayerTurn = true;

        //The total of remain dominos for each player
        int humanPlayerTrayTotal;
        int compPlayerTrayTotal;

        //Add 7 dominos to the Human Players Tray
        for(int i = 0; i < 7; i++){
            Player.humanTray.add(BoneYard.totalNumOfDominos.poll());
        }

        //Add 7 dominos to the Computers Tray
        for(int i = 0; i < 7; i++){
            Player.computerTray.add(BoneYard.totalNumOfDominos.poll());
        }

        //Add remaining dominos to the Boneyard Tray
        for(int i = 0; i < 14; i++){
            BoneYard.boneYardTray.add(BoneYard.totalNumOfDominos.poll());

        }

        //Read Players input for console version
        Scanner input = new Scanner(System.in);

        System.out.println("\nPrepare for Domino's");

        //While the BoneYard tray is not Empty then we continue game play.
        while(!(BoneYard.boneYardTray.isEmpty())){

            if(humanPlayerTurn){

                //Print total number of Dominos in BoneYard
                System.out.println("\n"+currentBoneYardCount+" Domino's left in the Boneyard");
                
                //Print the Human Players current Domino Tray
                System.out.print("Your Tray : ");
                printHumanTrayOfDoms();

                System.out.println("[P] Play a Domino");
                System.out.println("[D] Draw a Domino from Boneyard");
                System.out.println("[Q] Quit");
                String playerChoice = input.nextLine();
                
                //Based on Players letter choice, got to playersChoiceMethod
                //to determine what will happen
                playerChoiceMethod(playerChoice);
            }
        }


    }

    private static void playerChoiceMethod(String playerChoice) {
    }

    public static void printHumanTrayOfDoms(){
        for(int i = 0; i < Player.humanTray.size(); i++){
            System.out.print(Player.humanTray.get(i)+ " ");
        }

        System.out.println("\n");
    }
}
