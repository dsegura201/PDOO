
package irrgarten;

import java.util.ArrayList;

public class Game {

    private static final int MAX_ROUNDS = 10;
    private int currentPlayerIndex;
    private String log;
 
    private Player currentPlayer;
    private ArrayList<Player> players;
    private ArrayList<Monster> monsters;
    private Labyrinth labyrinth;
    
    public Game (int nplayers) {
        
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        currentPlayerIndex = Dice.whoStarts(nplayers);
        log = "";

        for (int i = 0; i < nplayers; i++) {
            
        }

        //labyrinth.spreadPlayers(players);
        //configureLabyrinth();

    }

    public boolean finished() {
        return labyrinth.haveAWinner();
    }

    public boolean nextStep (Directions preferredDirection) {
        throw new UnsupportedOperationException();
    }

    public GameState getGameState () {
        return new GameState(labyrinth.toString(), players.toString(), monsters.toString(), currentPlayerIndex, finished(), log);
    }

    ////////////////////////////////////////////////
    //private void configureLabyrinth () {

    //}

    ////////////////////////////////////////////////
    //private void nextPlayer () {
        
    //}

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
        log += "El jugador ha ganado la partida!\n";
    }

    private void logMonsterWon () {
        log += "El monstruo ha ganado la partida!\n";
        
    }

    private void logResurrected () {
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
    }
}