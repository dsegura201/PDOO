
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
            
    
    public Game(int nPlayers) {
        players = new ArrayList<>();
        monsters = new ArrayList<>();
        currentPlayerIndex = Dice.whoStarts(nPlayers);
        log = "";
        for (int i = 0; i < nPlayers; i++) {
            Player player = new Player((char) (i + '0'),
                    Dice.randomIntelligence(), Dice.randomStrength());
            players.add(i, player);
        }
        currentPlayer = players.get(currentPlayerIndex);
        labyrinth = new Labyrinth(12, 12, 2, 10);
        configureLabyrinth();
        labyrinth.spreadPlayers(players);
    } 
    
    public boolean finished() {
        return labyrinth.haveAWinner();
    }
    
    public GameState getGameState() {
        return new GameState(labyrinth.toString(), players.toString(), 
                monsters.toString(), currentPlayerIndex, finished(), log);
    }
    
    public void configureLabyrinth() {
        
    }
    
    // Actualizar los *2 atributos que indican el jugador actual
    private void nextPlayer() {
        if (currentPlayerIndex == players.size() - 1) {
            currentPlayerIndex = 0;
        }
        else {
            currentPlayerIndex++;
        } 
        // importante!: siempre que actualicemos el index, 
        // hay que actualiz current
        currentPlayer = players.get(currentPlayerIndex); 
    }
    
    private void logPlayerWon() {
        log += "El jugador ha ganado el combate!\n";
    }

    private void logMonsterWon() {
        log += "El monstruo ha ganado el combate!\n";

    }

    private void logResurrected() {
        log += "El jugador ha resucitado!\n";
    }

    private void logPlayerSkipTurn() {
        log += "El jugador ha perdido el turno por estar muerto!\n";
    }

    private void logPlayerNoOrders() {
        log += "El jugador no ha seguido las instrucciones del jugador humano!\n";
    }


    private void logNoMonster() {
        log += "El jugador se ha movido a una celda vacia o no ha sido posible moverse!\n";
    }

    private void logRounds(int rounds, int max) {
        log += "Se han producido un total de "
                + rounds + " de un maximo de " + max + " rondas\n";
    }
}
