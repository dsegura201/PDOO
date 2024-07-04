
package main;

 import irrgarten.Game;
import irrgarten.UI.GraphicalUI; 
import irrgarten.controller.Controller;
 
public class Main {
    public static void main(String[] args) {
        int numeroJugadores = 2;
        GraphicalUI view = new GraphicalUI();
        Game game = new Game(numeroJugadores);
        Controller controller = new Controller (game, view);
        controller.play();
    }
}