package irrgarten.controller;

import irrgarten.Directions;
import irrgarten.Game;
import irrgarten.UI.UI;

public class Controller {

    private Game game;
    private UI view;

    public Controller(Game game, UI view) {
        this.game = game;
        this.view = view;
    }

    public void play() {
        boolean endOfGame = false;
        boolean pressed = false;
        while (!endOfGame) {
            view.showGame(game.getGameState());
            if (!game.getGameState().getEarthquake()) {
                pressed = view.earthquake(); // si lo presiono o no
                if (pressed) {
                    game.moveAllPlayers();
                    view.showGame(game.getGameState());
                }
            }
            Directions direction = view.nextMove(); // get_direct. de cursor, se enseña despues!!
            endOfGame = game.nextStep(direction);
        }
        
        
        
        
        
        // FIN
        view.showGame(game.getGameState());
        if (game.getGameState().getWinner()) {
            System.out.println("Ha ganado el jugador: " + game.getGameState().getCurrentPlayer());
        }
    }

}
