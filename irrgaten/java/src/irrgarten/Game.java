
package irrgarten;

import java.util.ArrayList;

public class Game {

    private static final int MAX_ROUNDS = 10;
    private int currentPlayerIndex;
    private String log;
<<<<<<< HEAD
 
    private Player currentPlayer;
    private ArrayList<Player> players;
    private ArrayList<Monster> monsters;
    private Labyrinth labyrinth;
=======

    // arrays!!
    private ArrayList<Player> currentplayer;
    private ArrayList<Player> players;
    private ArrayList<Monster> monsters;
    private ArrayList<Labyrinth> labyrinth;
>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9

    /*
     * En el constructor hay que crear los jugadores y añadirlos 
     * al contenedor adecuado, determinar quien va a empezar y 
     * fijar el jugador con el turno. Inicializa también el atributo 
     * contenedor de monstruos de instancia un laberinto para inicializar 
     * el atributo labyrinth. 
     * Inicializa el resto de atributos con los
     * valores iniciales que consideres apropiados. 
     * Para finalizar, se debe llamar al método que configura
     * el laberinto y al que reparte los jugadores por el mismo.
     * 
     */
    public Game (int nplayers) {
<<<<<<< HEAD
        
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        currentPlayerIndex = Dice.whoStarts(nplayers);
        log = "";
=======
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        labyrinth = new ArrayList<>();
        currentplayer = new ArrayList<>();
        

        Dice.whoStarts(nplayers);

>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9

        for (int i = 0; i < nplayers; i++) {
            
        }

<<<<<<< HEAD
        labyrinth.spreadPlayers(players);
        configureLabyrinth();

    }

    public boolean finished() {
        return labyrinth.haveAWinner();
=======
        // llamar a consrtuctor de laberinto
        Labyrinth.spreadPlayers(players);

    }

    ///////////////////////////////////////////////////
    public boolean finished() {
        //?? static
        return Labyrinth.haveAWinner();
>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9
    }

    public boolean nextStep (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

<<<<<<< HEAD
    ////////////////////////////////////////////////
    public GameState getGameState () {

    }

    ////////////////////////////////////////////////
=======
    public GameState getGameState () {
        GameState game = new GameState();
    }

>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9
    private void configureLabyrinth () {

    }

<<<<<<< HEAD
    ////////////////////////////////////////////////
    private void nextPlayer () {
        
=======
    private void nextPlayer () {
        currentPlayerIndex++;



>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9
    }

    private Directions actualDirection (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

    private GameCharacter combat (Monster monster) {
        throw new UnsupportedOperationException();
    }

    private void manageReward (GameCharacter winner) {
        throw new UnsupportedOperationException();
    }

    private void manageResurrection () {
        throw new UnsupportedOperationException();
    }

    private void logPlayerWon () {
<<<<<<< HEAD
        log += "El jugador ha ganado la partida!\n";
    }

    private void logMonsterWon () {
        log += "El monstruo ha ganado la partida!\n";
=======

    }

    private void logMonsterWon () {
>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9
        
    }

    private void logResurrected () {
<<<<<<< HEAD
        log += "El jugador ha resucitado!\n";
    }

    private void logPlayerSkipTurn () {
        log += "El jugador ha perdido el turno por estar muerto!\n";
    }

    private void logPlayerNoOrders () {
        log += "El jugador no ha seguido las instrucciones del jugador humano!\n";
    }

    private void logNoMonster () {
        log += "El jugador se ha movido a una celda vacia o ha sido posible moverse!\n";
    }

    private void logRounds (int rounds, int max) {
        log += "Se han producido un total de " + rounds + " de un maximo de " + max + " rondas\n";
=======
        
    }

    private void logPlayerSkipTurn () {
        
    }

    private void logPlayerNoOrders () {
        
    }

    private void logNoMonster () {
        
    }

    private void logRounds (int rounds, int max) {
        
>>>>>>> 0f87e80f97fd087db6b195413d3d74506c2359d9
    }
}
