
package main;

import irrgarten.Game;
import irrgarten.UI.TextUI;
import irrgarten.controller.Controller;


public class mainJava {
    public static void main(String[] args) { 
        int nPlayers = 1;
        Game game = new Game(nPlayers);
        TextUI textUI = new TextUI();
        Controller controller = new Controller(game, textUI);
        controller.play();
    }  
}

/* 
public class mainJava {
    public static void main(String[] args) {
        Labyrinth labyrinth = new Labyrinth(5, 5, 2, 2);  
        System.out.println(labyrinth);
        Player p1 = new Player('1', Dice.randomIntelligence(), 2.3f);
        System.out.println(p1);
        labyrinth.putPlayer2D(-1, -1, 1, 2, p1);
        System.out.println(labyrinth);
    }  
}
    */