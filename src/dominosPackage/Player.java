package dominosPackage;

import java.util.*;
public class Player {

    public String toString(){
        return humanTray.toString();
    }

    public String toString2(){
        return computerTray.toString();
    }

    public static ArrayList<Domino> humanTray = new ArrayList<>();

    static ArrayList<Domino> computerTray = new ArrayList<>();
}
