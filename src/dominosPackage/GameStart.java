package dominosPackage;

import java.util.Scanner;

public class GameStart {

    //private static BoneYard boneYard = new BoneYard();
    private static final PlayingBoard playingBoard = new PlayingBoard();
    static Player computerPlayer = new Player();
    static Player humanPlayer = new Player();

    static Boolean computerMadeMove = false;
    static int currentBoneYardCount = 14;

    static boolean firstDominoRotation = true;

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
        while(!(BoneYard.boneYardTray.isEmpty()) && (!(Player.humanTray.isEmpty()) || !(Player.computerTray.isEmpty()))){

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
                
                //Based on Players letter choice, go to playersChoiceMethod
                //to determine how the game will respond
                playerChoiceMethod(playerChoice);

                //Return from playerChoiceMethod we will change the
                //human players turn to equal false
                humanPlayerTurn = false;
            }
            else{
                System.out.println("\nComputer Players Turn");

                // Check if Computer Player has any possible move.
                // This happens by matching a played domino from the human player or having a 0 (which is wild)
                // If the computer player does not have any move, then go into this if statement
                if(!(playingBoard.getCheckIfComputerPlayerHasAnyValidMove(computerPlayer))){
                    System.out.println("Computer Player does not have valid move, draws from Boneyard");

                    Player.computerTray.add(BoneYard.boneYardTray.remove(0));
                    currentBoneYardCount--;

                    PlayingBoard.printPlayingBoardAsDominoes();
                    System.out.println("\n");

                    // We need this do while loop because if the computer never takes a turn we must keep
                    // doing the part of the code over and over until the computer can finally make a move
                    // or the Boneyard runs out of dominos.
                    do{

                        findLeftMoveForComputerPlayer();

                        if(!computerMadeMove){
                            findRightMoveForComputerPlayer();
                        }

                        if(!computerMadeMove || !(BoneYard.boneYardTray.isEmpty())){

                            Player.computerTray.add(BoneYard.boneYardTray.remove(0));
                        }
                    }while(!computerMadeMove);
                }
                else{

                    if(playingBoard.getCheckIfComputerPlayerHasAnyValidMove(computerPlayer)){
                        findLeftMoveForComputerPlayer();

                        if(computerMadeMove != true){
                            findRightMoveForComputerPlayer();
                        }

                        System.out.println("Current Playing Board: ");
                        PlayingBoard.printPlayingBoardAsDominoes();
                    }
                }
                computerMadeMove = false;
                humanPlayerTurn = true;
                if(Player.humanTray.isEmpty()){
                    System.out.println("Human Player has an empty tray");
                    break;
                }
                if(Player.computerTray.isEmpty()){
                    System.out.println("Computer Player has an empty tray");
                    break;
                }
            }
        }

        humanPlayerTrayTotal = totalScoreForHumanPlayer();
        compPlayerTrayTotal = totalScoreForComputerPlayer();


        if(BoneYard.boneYardTray.isEmpty()) {
            System.out.println("Boneyard is now empty and the game is over");
        }

        System.out.println("Human player total of Dominos: "+ humanPlayerTrayTotal);
        System.out.println("Computer player total of Dominos:  "+ compPlayerTrayTotal);

        if(humanPlayerTrayTotal < compPlayerTrayTotal){
            System.out.println("Human Player wins the game!");
        }
        else if(compPlayerTrayTotal < humanPlayerTrayTotal){
            System.out.println("Computer Player wins the game!");
        }
    }

    public static int totalScoreForHumanPlayer(){
        int sum = 0;
        for(int i = 0; i < Player.humanTray.size(); i++){
            Domino addDomino = Player.humanTray.get(i);
            sum += addDomino.getDominoLeftValue() + addDomino.getDominoRightValue();
        }
        return sum;
    }

    public static int totalScoreForComputerPlayer(){
        int sum = 0;
        for(int i = 0; i < Player.computerTray.size(); i++){
            Domino addDomino = Player.computerTray.get(i);
            sum += addDomino.getDominoLeftValue() + addDomino.getDominoRightValue();
        }
        return sum;
    }


    private static void playerChoiceMethod(String playerChoice) {

        Scanner input;

        try{
            switch (playerChoice){
                case "p" -> {
                    int number;

                    printHumanTrayOfDoms();
                    System.out.println("Choose any Domino from your tray:");

                    if(firstDominoRotation) {
                        System.out.println("Select any number from 0 to 6");
                        firstDominoRotation = false;
                    }

                    input = new Scanner(System.in);
                    playerChoice = input.nextLine();

                    number = Integer.parseInt((playerChoice));
                    System.out.println("Player selected domino #"+ number);

                    if(!(playingBoard.getCheckIfHumanPlayerHasAnyValidMove(humanPlayer))){
                        System.out.println("Human player does not have a valid move, drew from Boneyard");
                        System.out.println("Please see if you have a valid play now");
                        Player.humanTray.add(BoneYard.boneYardTray.remove(0));
                        System.out.println(Player.humanTray);

                        firstDominoRotation = false;
                        inputMethod();

                    }

                    String sideChoice = getLeftOrRightSide();

                    if(sideChoice.equals("l")){
                        Domino dominoChosenByPlayer = Player.humanTray.get(Integer.parseInt((playerChoice)));

                        if(!playingBoard.getCheckForValidMove(dominoChosenByPlayer)){
                            printNotValidMove();
                            playerChoice = input.nextLine();
                            playerChoiceMethod(playerChoice);
                            System.out.println("Current playingBoard "+ PlayingBoard.visualPlayingBoard);
                        }
                        else{

                            getRotateDomino(dominoChosenByPlayer);

                            if(!(playingBoard.getCheckIfLeftRotateDominoIsValid(dominoChosenByPlayer))){
                                printNotValidMove();
                                playerChoice = input.nextLine();
                                playerChoiceMethod(playerChoice);
                            }
                            else{

                                PlayingBoard.visualPlayingBoard.addFirst(Player.humanTray.get(Integer.parseInt(playerChoice)));
                                Player.humanTray.remove(dominoChosenByPlayer);
                                System.out.println(playingBoard);
                            }
                        }
                    } else if(sideChoice.equals("r")){
                        Domino dominoChosenByPlayer = Player.humanTray.get(Integer.parseInt(playerChoice));

                        if(!playingBoard.getCheckForValidMove(dominoChosenByPlayer)){
                            printNotValidMove();
                            playerChoice = input.nextLine();
                            playerChoiceMethod(playerChoice);
                            System.out.println("Current playing board "+ PlayingBoard.visualPlayingBoard);
                        } else{

                            getRotateDomino(dominoChosenByPlayer);

                            if(!(playingBoard.getCheckIfRightRotateDominoIsValid(dominoChosenByPlayer))){
                                printNotValidMove();
                                playerChoice = input.nextLine();
                                playerChoiceMethod(playerChoice);
                            } else{

                                PlayingBoard.visualPlayingBoard.addLast(Player.humanTray.get(Integer.parseInt(playerChoice)));
                                Player.humanTray.remove(dominoChosenByPlayer);
                                System.out.println(playingBoard);
                            }
                        }
                    }
                }
                case "d" -> {
                    System.out.println("Drawing from Boneyard");
                    currentBoneYardCount--;
                    System.out.println(currentBoneYardCount + " domino's in the Boneyard");

                    System.out.println("Current Playing Board: ");
                    PlayingBoard.printPlayingBoardAsDominoes();

                    if(!BoneYard.boneYardTray.isEmpty()){
                        Player.humanTray.add(BoneYard.boneYardTray.remove(0));
                        System.out.println("\nPlayer Tray: ");
                        printHumanTrayOfDoms();
                        System.out.println("[P] Play Domino");
                        System.out.println("[D] Draw from Boneyard");
                        System.out.println("[Q] Quit");
                        inputMethod();
                    }
                }
                case "q" -> {
                    System.out.println("Player Quit the Game");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Try a valid Argument");
                    System.out.println("[P] Play Domino");
                    System.out.println("[D] Draw from Boneyard");
                    System.out.println("[Q] Quit");
                    inputMethod();
                }
            }
        }catch (NumberFormatException e){

            printNotValidMove();
            inputMethod();
        }catch (IndexOutOfBoundsException e){

            printNotValidMove();
            inputMethod();
        }
    }

    private static void printNotValidMove(){
        PlayingBoard.printPlayingBoardAsDominoes();
        System.out.println("Not Valid Move, PLease Try Again");
        System.out.println("[P] Play Domino");
        System.out.println("[D] Draw from Boneyard");
        System.out.println("[Q] Quit");
    }

    private static void getRotateDomino(Domino domino){
        Scanner input = new Scanner(System.in);
        System.out.println("Do you want to rotate the Domino? y/n");
        String playerChoice = input.nextLine();

        if(playerChoice.equals("y")){
            domino.rotateDomino();
            System.out.println("rotated domino "+domino);
        }
        else if(playerChoice.equals("n")){
            System.out.println("Player did not rotate Domino");
        }
        else{
            System.out.println("Choose Valid option");
            getRotateDomino(domino);
        }
    }

    private static void inputMethod(){
        String playerChoice;
        Scanner input;
        input = new Scanner(System.in);
        playerChoice = input.nextLine();
        playerChoiceMethod(playerChoice);
    }

    private static String getLeftOrRightSide() {
        Scanner input = new Scanner(System.in);
        System.out.println("Left or Right side of Domino? L or R");
        String playerChoice = input.nextLine();

        if(playerChoice.equals("l")){
            System.out.println("You chose left side");
            return "l";
        }
        else if(playerChoice.equals("r")){
            System.out.println("You chose Right side");
            return "r";
        }
        else{
            System.out.println("Choose a Valid Option\n");
            getLeftOrRightSide();
        }
        return playerChoice;
    }





    public static void printHumanTrayOfDoms(){
        for(int i = 0; i < Player.humanTray.size(); i++){
            System.out.print(Player.humanTray.get(i)+ " ");
        }

        System.out.println("\n");
    }

    private static void findLeftMoveForComputerPlayer(){
        for(int i = 0; i < Player.computerTray.size(); i++){
            Domino compDomino = Player.computerTray.get(i);

            if(compDomino.getDominoRightValue() == (PlayingBoard.visualPlayingBoard.getFirst().getDominoLeftValue()) ||
            compDomino.getDominoRightValue() == 0){
                PlayingBoard.visualPlayingBoard.addFirst(compDomino);

                Player.computerTray.remove(i);
                GameStart.computerMadeMove = true;

                break;
            }
            else{

                rotateComputerDomino(compDomino);

                if(compDomino.getDominoRightValue() == (PlayingBoard.visualPlayingBoard.getFirst().getDominoLeftValue())
                || compDomino.getDominoRightValue() == 0){
                    PlayingBoard.visualPlayingBoard.addFirst(compDomino);
                    Player.computerTray.remove(i);
                    computerMadeMove = true;
                    break;
                }
                computerMadeMove = false;

                rotateComputerDomino(compDomino);
            }
        }
    }

    private static void findRightMoveForComputerPlayer() {
        playingBoard.getCheckIfComputerPlayerHasAnyValidMove(computerPlayer);

        for(int i = 0; i < Player.computerTray.size(); i++){

            Domino compDomino = Player.computerTray.get(i);

            if(compDomino.getDominoLeftValue() == (PlayingBoard.visualPlayingBoard.getLast().getDominoRightValue()) ||
                    compDomino.getDominoLeftValue() == 0){

                PlayingBoard.visualPlayingBoard.addLast(compDomino);

                Player.computerTray.remove(i);

                computerMadeMove = true;

                break;
            }
            else{
                rotateComputerDomino(compDomino);

                if(compDomino.getDominoLeftValue() == (PlayingBoard.visualPlayingBoard.getLast().getDominoRightValue())
                || compDomino.getDominoLeftValue() == 0){

                    PlayingBoard.visualPlayingBoard.addLast(compDomino);

                    Player.computerTray.remove(i);

                    computerMadeMove = true;

                    break;

                }
            }
        }
    }

    private static void rotateComputerDomino(Domino domino){
        domino.rotateDomino();
    }
}
