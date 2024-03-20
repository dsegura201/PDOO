
package main;

import irrgarten.Game;
import irrgarten.UI.TextUI;
import irrgarten.controller.Controller;

public class Java {
    public static void main (String[] args) {
        int nplayers = 1;
        Game game = new Game(nplayers);
        Controller controller = new Controller(game, null);
        controller.play();
    }
}