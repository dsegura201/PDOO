
package main;

import irrgarten.Game;
import irrgarten.UI.TextUI; 
import irrgarten.controller.Controller;

public class MainGUI {
    public static void main(String[] args) {
        int nplayers = 1;
        Game game = new Game(nplayers);
        TextUI textUI = new TextUI();
        Controller controller = new Controller(game, textUI);
        controller.play();
    }
}