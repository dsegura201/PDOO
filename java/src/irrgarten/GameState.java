/**
 * @file GameState.java
 * 
 * @brief Clase que representa el estado actual del juego.
 */

package irrgarten;

/**
 * @class GameState
 * @brief Representa el estado actual del juego incluyendo laberinto,
 *        jugadores, monstruos, jugador actual, estado de victoria y log de
 *        eventos.
 */
public class GameState {

    private String labyrinth; /**< Representación del laberinto en el juego */
    private String players; /**< Representación de los jugadores */
    private String monsters; /**< Representación de los monstruos */
    private int currentPlayer; /**< Índice del jugador actual */
    private boolean winner; /**< Indica si el juego ha sido ganado */
    private String log; /**< Registro de eventos ocurridos durante el juego */
    
    private boolean earthquake;

    /**
     * @brief Constructor de GameState.
     * 
     * @param labyrinth     Representación del laberinto.
     * @param players       Representación de los jugadores.
     * @param monsters      Representación de los monstruos.
     * @param currentPlayer Índice del jugador actual.
     * @param winner        Indicador de victoria.
     * @param log           Registro de eventos.
     */
    public GameState(String labyrinth, String players, String monsters,
            int currentPlayer, boolean winner, String log, boolean earthquake) {
        this.labyrinth = labyrinth;
        this.players = players;
        this.monsters = monsters;
        this.currentPlayer = currentPlayer;
        this.winner = winner;
        this.log = log;
        
        this.earthquake = earthquake;
    }

    /**
     * @brief Obtiene la representación del laberinto.
     * @return El laberinto.
     */
    public String getLabyrinth() {
        return labyrinth;
    }

    /**
     * @brief Obtiene la representación de los jugadores.
     * @return Los jugadores.
     */
    public String getPlayers() {
        return players;
    }

    /**
     * @brief Obtiene la representación de los monstruos.
     * @return Los monstruos.
     */
    public String getMonsters() {
        return monsters;
    }

    /**
     * @brief Obtiene el índice del jugador actual.
     * @return Índice del jugador actual.
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * @brief Indica si el juego ha sido ganado.
     * @return Verdadero si hay ganador, falso en caso contrario.
     */
    public boolean getWinner() {
        return winner;
    }

    /**
     * @brief Obtiene el registro de eventos del juego.
     * @return El log de eventos.
     */
    public String getLog() {
        return log;
    }
    
    public boolean getEarthquake() {
        return earthquake;
    }
}
