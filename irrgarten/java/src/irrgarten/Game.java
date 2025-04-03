
package irrgarten;

import java.util.ArrayList;

// revisar en todas las clases java y ruby la visibliadad !!!!!!!!!!!!1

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
        // cambiarlo
        labyrinth.addBlock(Orientation.HORIZONTAL, 2, 1, 3);
        Monster m1 = new Monster("M1", Dice.randomIntelligence(), Dice.randomStrength());
        Monster m2 = new Monster("M2", Dice.randomIntelligence(), Dice.randomStrength());
        labyrinth.addMonster(0, 2, m1);
        labyrinth.addMonster(3, 1, m2);
        monsters.add(m1);
        monsters.add(m2);
    }
    
    // ??
    public Directions actualDirection(Directions prefDirection) {
        int currentRow = currentPlayer.getRow();
        int currentCol = currentPlayer.getCol();
        ArrayList<Directions> validMoves = labyrinth.validMoves(currentRow, currentCol);
        Directions output = currentPlayer.move(prefDirection, validMoves);
        return output;
    }

    public GameCharacter combat(Monster monster) {
        int rounds = 0;
        GameCharacter winner = GameCharacter.PLAYER;
        float playerAttack = currentPlayer.attack();
        boolean lose = monster.defend(playerAttack);
        while (!lose && rounds < MAX_ROUNDS) {
            winner = GameCharacter.MONSTER;
            rounds++;
            float monsterAttack = monster.attack();
            lose = currentPlayer.defend(monsterAttack);
            if (!lose) {
                playerAttack = currentPlayer.attack();
                winner = GameCharacter.PLAYER;
                lose = monster.defend(playerAttack);
            }
        }
        logRounds(rounds, MAX_ROUNDS);
        return winner;
    }

    public void manageReward(GameCharacter winner) {
        if (winner == GameCharacter.PLAYER) {
            currentPlayer.receiveReward();
            logResurrected();
        } else {
            logMonsterWon();
        }
    }

    public void manageResurrection() {
        boolean resurrect = Dice.resurrectPlayer();
        if (resurrect) {
            currentPlayer.resurrect();
            logResurrected();
        } else {
            logPlayerSkipTurn();
        }
    }

    // QUE ES ESTO?
    public boolean nextStep(Directions prefDirection) {
        log = "";
        boolean isDead = currentPlayer.dead();
        if (!isDead) {
            Directions direction = actualDirection(prefDirection);
            if (direction != prefDirection) {
                logPlayerNoOrders();
            }
            Monster monster = labyrinth.putPlayer(direction, currentPlayer);
            if (monster == null) {
                logNoMonster();
            } else {
                GameCharacter winner = combat(monster);
                manageReward(winner);
            }
        } else {
            manageResurrection();
        }
        boolean endGame = finished();
        if (!endGame) {
            nextPlayer();
        }
        return endGame;
    }

    private void nextPlayer() {
        if (currentPlayerIndex == players.size() - 1) {
            currentPlayerIndex = 0;
        } else {
            currentPlayerIndex++;
        }
        // Actualizar los *2 atributos que indican el jugador actual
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
