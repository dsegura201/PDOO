/**
 * @file GameState.java
 * @brief Clase que representa el estado del juego en Irrgarten.
 *
 * Este archivo contiene la clase GameState que representa el estado del juego en el juego Irrgarten.
 */

 package irrgarten;

/**
 * Clase que representa el estado del juego.
 */
public class GameState {
    private String labyrinth;       /// < Estado del laberinto 
    private String players;         /// < Estado de los jugadores 
    private String monsters;        /// < Estado de los monstruos 
    private int currentPlayer;      /// < Índice del jugador actual 
    private boolean winner;         /// < Indicador de si hay un ganador 
    private String log;             /// < Registro de eventos 
    private boolean earthquake;             
    
    /**
     * Constructor de la clase GameState.
     * @param labyrinth Estado del laberinto.
     * @param players Estado de los jugadores.
     * @param monsters Estado de los monstruos.
     * @param currentPlayer Índice del jugador actual.
     * @param winner Indicador de si hay un ganador.
     * @param log Registro de eventos.
     */
    public GameState(String labyrinth, String players, String monsters, int currentPlayer, boolean winner, String log, boolean earthquake) {
        this.labyrinth = labyrinth;        
        this.players = players;          
        this.monsters = monsters;          
        this.currentPlayer = currentPlayer;  
        this.winner = winner;             
        this.log = log;                
        this.earthquake = earthquake;
    }

    /**
     * Método para obtener el estado del laberinto.
     * @return El estado del laberinto.
     */
    public String getLabyrinth() {
        return labyrinth;
    }
    
    public boolean getEarthquake() {
        return earthquake;
    }

    /**
     * Método para obtener el estado de los jugadores.
     * @return El estado de los jugadores.
     */
    public String getPlayers() {
        return players;
    }

    /**
     * Método para obtener el estado de los monstruos.
     * @return El estado de los monstruos.
     */
    public String getMonsters() {
        return monsters;
    }

    /**
     * Método para obtener el índice del jugador actual.
     * @return El índice del jugador actual.
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Método para obtener el indicador de si hay un ganador.
     * @return Verdadero si hay un ganador, falso en caso contrario.
     */
    public boolean getWinner() {
        return winner;
    }

    /**
     * Método para obtener el registro de eventos.
     * @return El registro de eventos.
     */
    public String getLog() {
        return log;
    }
}