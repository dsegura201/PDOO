
package irrgarten;

import java.util.ArrayList;

public class Game {

    private static final int MAX_ROUNDS = 10;
    private int currentPlayerIndex;
    private String log;

    // arrays!!
    private ArrayList<Player> currentplayer;
    private ArrayList<Player> players;
    private ArrayList<Monster> monsters;
    private ArrayList<Labyrinth> labyrinth;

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
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        labyrinth = new ArrayList<>();
        currentplayer = new ArrayList<>();
        

        Dice.whoStarts(nplayers);


        for (int i = 0; i < nplayers; i++) {
            
        }

        // llamar a consrtuctor de laberinto
        Labyrinth.spreadPlayers(players);

    }

    ///////////////////////////////////////////////////
    public boolean finished() {
        //?? static
        return Labyrinth.haveAWinner();
    }

    public boolean nextStep (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

    public GameState getGameState () {
        GameState game = new GameState();
    }

    private void configureLabyrinth () {

    }

    private void nextPlayer () {
        currentPlayerIndex++;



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

    }

    private void logMonsterWon () {
        
    }

    private void logResurrected () {
        
    }

    private void logPlayerSkipTurn () {
        
    }

    private void logPlayerNoOrders () {
        
    }

    private void logNoMonster () {
        
    }

    private void logRounds (int rounds, int max) {
        
    }
}
