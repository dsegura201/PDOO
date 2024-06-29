/**
 * @file Controller.java
 * @brief Controlador principal del juego de Irrgarten.
 *
 * Este archivo contiene la clase Controller que maneja la lógica principal del juego.
 */

package irrgarten.controller;

import irrgarten.Directions;
import irrgarten.Game;
import irrgarten.UI.GraphicalUI;

/**
 * @class Controller
 * @brief Clase que controla el flujo principal del juego.
 *
 *        La clase Controller es responsable de interactuar con la vista (UI) y
 *        el modelo (Game) para
 *        manejar el flujo del juego.
 */
public class Controller {
    private Game game;
    private GraphicalUI view;

    /** < Instancia de la interfaz de usuario */

    /**
     * @brief Constructor de la clase Controller.
     * 
     * @param game Instancia del juego.
     * @param view Instancia de la interfaz de usuario.
     */
    public Controller(Game game, GraphicalUI view) {
        this.game = game;
        this.view = view;
    }

    /**
     * @brief Método principal para iniciar y controlar el flujo del juego.
     *
     *        Este método contiene el bucle principal del juego donde se muestra el
     *        estado del juego,
     *        se solicita el próximo movimiento del jugador, y se actualiza el
     *        estado del juego hasta
     *        que el juego termine.
     */
    public void play() {
        boolean endOfGame = false;
        boolean conversion;
        while (!endOfGame) {
            view.showGame(game.getGameState()); 
            if (!game.getGameState().getEarthquake()) { // si no ha habido
                conversion = view.makeEarthquake();
                if (conversion) { // si presiono si
                    game.earthquake();
                    view.showGame(game.getGameState());
                }  
            }
            Directions direction = view.nextMove();
            endOfGame = game.nextStep(direction);
        }
        view.showGame(game.getGameState());
        System.out.println("Ha ganado el jugador nº: " + game.getGameState().getCurrentPlayer());
    }
}