
package irrgarten;

import java.util.ArrayList;

/**
 * Clase que representa un juego en un laberinto.
 */
public class Game {

    private static final int MAX_ROUNDS = 10; ///< Número máximo de rondas
    private int currentPlayerIndex; ///< Índice del jugador actual
    private String log; ///< Registro de eventos del juego
    private Player currentPlayer; ///< Jugador actual
    private ArrayList<Player> players; ///< Lista de jugadores
    private ArrayList<Monster> monsters; ///< Lista de monstruos
    private Labyrinth labyrinth; ///< Laberinto del juego
     
    /**
     * Constructor de la clase Game.
     * @param nplayers Número de jugadores en el juego.
     */ 
    public Game (int nplayers) {
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        currentPlayerIndex = Dice.whoStarts(nplayers);
        log = "";
        for (int i = 0; i < nplayers; i++) {
            Player player = new Player ((char) (i + '0'), 
            Dice.randomIntelligence(), Dice.randomStrength());
            players.add(i, player); 
        }
        currentPlayer = players.get(currentPlayerIndex);
        labyrinth = new Labyrinth(10, 10, 2, 3);
        configureLabyrinth();
        labyrinth.spreadPlayers(players);
    }

    /**
     * Comprueba si el juego ha terminado.
     * @return Verdadero si el juego ha terminado, falso en caso contrario.
     */
    public boolean finished() {
        return labyrinth.haveAWinner();
    }

    /**
     * Realiza el siguiente paso en el juego.
     * @param preferredDirection Dirección preferida para el siguiente paso.
     * @return Verdadero si el paso se realizó con éxito, falso en caso contrario.
     */
    public boolean nextStep (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

    /**
     * Obtiene el estado actual del juego.
     * @return Estado actual del juego.
     */
    public GameState getGameState () {
        return new GameState(labyrinth.toString(), players.toString(), monsters.toString(), 
        currentPlayerIndex, finished(), log);
    }
        
    /**
     * Configura el laberinto para el juego.
     */
    private void configureLabyrinth () {
        throw new UnsupportedOperationException();
    }

    /**
     * Cambia al siguiente jugador.
     */
    private void nextPlayer () {
        if (currentPlayerIndex == players.size()-1)
            currentPlayerIndex = 0;
        else
            currentPlayerIndex++;
        currentPlayer = players.get(currentPlayerIndex);
    }

    /**
     * Obtiene la dirección actual del jugador.
     * @param preferredDirection Dirección preferida por el jugador.
     * @return Dirección actual del jugador.
     */
    private Directions actualDirection (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

    /**
     * Realiza un combate entre un jugador y un monstruo.
     * @param monster Monstruo con el que se realizará el combate.
     * @return Personaje que ganó el combate.
     */
    private GameCharacter combat (Monster monster) {
        throw new UnsupportedOperationException();
    }

    /**
     * Gestiona la recompensa para el personaje ganador.
     * @param winner Personaje ganador del combate.
     */
    private void manageReward (GameCharacter winner) {
        throw new UnsupportedOperationException();
    }

    /**
     * Gestiona la resurrección del jugador.
     */
    private void manageResurrection () {
        throw new UnsupportedOperationException();
    }

    /**
     * Registra que el jugador ha ganado la partida.
     */
    private void logPlayerWon () {
        log += "El jugador ha ganado la partida!\n";
    }

    /**
     * Registra que el monstruo ha ganado la partida.
     */
    private void logMonsterWon () {
        log += "El monstruo ha ganado la partida!\n";
        
    }

    /**
     * Registra que el jugador ha sido resucitado.
     */
    private void logResurrected () {
        log += "El jugador ha resucitado!\n";
    }

    /**
     * Registra que el jugador ha perdido el turno por estar muerto.
     */
    private void logPlayerSkipTurn () {
        log += "El jugador ha perdido el turno por estar muerto!\n";
    }

    /**
     * Registra que el jugador no ha seguido las 
     * instrucciones del jugador humano.
     */
    private void logPlayerNoOrders () {
        log += "El jugador no ha seguido las instrucciones del jugador humano!\n";
    }

    /**
     * Registra que el jugador se ha movido a una celda 
     * vacía o no ha sido posible moverse.
     */
    private void logNoMonster () {
        log += "El jugador se ha movido a una celda vacía o no ha sido posible moverse!\n";
    }

    /**
     * Registra el número de rondas jugadas.
     * @param rounds Número de rondas jugadas.
     * @param max Número máximo de rondas permitidas.
     */
    private void logRounds (int rounds, int max) {
        log += "Se han producido un total de " + rounds + " de un máximo de " + max + " rondas\n";
    }
}