
package main;

import irrgarten.Game;
import irrgarten.UI.TextUI;
import irrgarten.controller.Controller;;

public class mainJava {
    public static void main(String[] args) {
        int nPlayers = 2;
        Game game = new Game(nPlayers);
        TextUI textUI = new TextUI();
        Controller controller = new Controller(game, textUI);
        controller.play();
    }  
}