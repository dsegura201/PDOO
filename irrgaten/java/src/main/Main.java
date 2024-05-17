
package main;

import irrgarten.Game;
import irrgarten.UI.TextUI; 
import irrgarten.controller.Controller;

public class Main {
    public static void main(String[] args) {
        //GraphicalUI UI = new GraphicalUI();
        //int n_players = 1;
        //Game game = new Game(n_players);
        //Controller controller = new Controller (game, UI);
        //controller.play();
        TextUI UI = new TextUI();
        int n_players = 1;
        Game game = new Game(n_players);
        Controller controller = new Controller (game, UI);
        controller.play();
    }
}