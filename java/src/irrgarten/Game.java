/**
 * @file Game.java
 * 
 * @brief Clase que gestiona la lógica principal del juego Irrgarten.
 */

 package irrgarten;

 import java.util.ArrayList;
 
 /**
  * @class Game
  * @brief Controla el flujo general del juego, incluyendo jugadores, monstruos y el laberinto.
  */
 public class Game {
 
     private static final int MAX_ROUNDS = 10; /**< Número máximo de rondas en un combate */
     
     private int currentPlayerIndex; /**< Índice del jugador actual */
     private String log; /**< Registro de eventos de la ronda actual */
 
     private Player currentPlayer; /**< Referencia al jugador actual */
     private ArrayList<Player> players; /**< Lista de jugadores en la partida */
     private ArrayList<Monster> monsters; /**< Lista de monstruos en el laberinto */
     private Labyrinth labyrinth; /**< Representación del laberinto */
     
     private boolean earthquake;
 
     /**
      * @brief Constructor de la clase Game.
      * @param nPlayers Número de jugadores que participan en el juego.
      */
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
         labyrinth = new Labyrinth(10, 10, 3, 3);
         configureLabyrinth();
         labyrinth.spreadPlayers(players);
         
         earthquake = false;
     }
 
     /**
      * @brief Verifica si el juego ha terminado.
      * @return Verdadero si hay un ganador.
      */
     public boolean finished() {
         return labyrinth.haveAWinner();
     }
     
     public void moveAllPlayers() {
         for (int i = 0; i < players.size(); i++) {
             Player p = players.get(i);
             labyrinth.movePlayer(p);
         }
         earthquake = true;
     }
     
     public boolean getEarthquake() {
         return earthquake;
     }
 
     /**
      * @brief Obtiene el estado actual del juego.
      * @return Instancia de GameState con toda la información relevante.
      */
     public GameState getGameState() {
         return new GameState(labyrinth.toString(), players.toString(),
                 monsters.toString(), currentPlayerIndex, finished(), log, getEarthquake());
     }
 
     /**
      * @brief Configura manualmente el laberinto con bloques y monstruos.
      */
     public void configureLabyrinth() {
            labyrinth.addBlock(Orientation.HORIZONTAL, 2, 1, 2);   
            labyrinth.addBlock(Orientation.VERTICAL, 3, 2, 2);    
            labyrinth.addBlock(Orientation.HORIZONTAL, 4, 4, 2);   
            labyrinth.addBlock(Orientation.VERTICAL, 5, 5, 1);      
            labyrinth.addBlock(Orientation.VERTICAL, 7, 2, 1);     
         Monster m1 = new Monster("M1", Dice.randomIntelligence(), Dice.randomStrength());  
        Monster m2 = new Monster("M2", Dice.randomIntelligence(), Dice.randomStrength());
        Monster m3 = new Monster("M3", Dice.randomIntelligence(), Dice.randomStrength());
        Monster m4 = new Monster("M4", Dice.randomIntelligence(), Dice.randomStrength());
        labyrinth.addMonster(0, 2, m1);   
        labyrinth.addMonster(2, 3, m2);
        labyrinth.addMonster(4, 4, m3);
         labyrinth.addMonster(2, 5, m4);
        monsters.add(m1);
        monsters.add(m2);
        monsters.add(m3);
        monsters.add(m4);
         }
 
     /**
      * @brief Determina la dirección final de movimiento del jugador según sus preferencias y posibilidades.
      * @param prefDirection Dirección preferida por el jugador.
      * @return Dirección final usada.
      */
     public Directions actualDirection(Directions prefDirection) {
         int currentRow = currentPlayer.getRow();
         int currentCol = currentPlayer.getCol();
         ArrayList<Directions> validMoves = labyrinth.validMoves(currentRow, currentCol);
         Directions output = currentPlayer.move(prefDirection, validMoves);
         return output;
     }
 
     /**
      * @brief Ejecuta un combate entre el jugador actual y un monstruo.
      * @param monster Monstruo con el que se combate.
      * @return Ganador del combate.
      */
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
 
     /**
      * @brief Otorga recompensas al jugador si gana el combate, y registra el resultado.
      * @param winner Ganador del combate.
      */
     public void manageReward(GameCharacter winner) {
         if (winner == GameCharacter.PLAYER) {
             currentPlayer.receiveReward();
             logPlayerWon();
         } else {
             logMonsterWon();
         }
     }
 
     /**
      * @brief Gestiona la resurrección del jugador si ha muerto.
      */
     public void manageResurrection() {
         boolean resurrect = Dice.resurrectPlayer();
         if (resurrect) {
             currentPlayer.resurrect();
             logResurrected(); 


             //////////////////////////////////////////////////////////////////
             FuzzyPlayer fuzzy = new FuzzyPlayer(currentPlayer);
             players.set(currentPlayerIndex, fuzzy);
             labyrinth.updatePlayers(fuzzy);  
             //////////////////////////////////////////////////////////////////
             

         } else {
             logPlayerSkipTurn();
         }
     }
 
     /**
      * @brief Ejecuta un paso de juego, ya sea movimiento, combate o resurrección.
      * @param prefDirection Dirección preferida por el jugador.
      * @return Verdadero si el juego ha terminado.
      */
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
 
     /**
      * @brief Avanza al siguiente jugador en la lista.
      */
     private void nextPlayer() {
         if (currentPlayerIndex == players.size() - 1) {
             currentPlayerIndex = 0;
         } else {
             currentPlayerIndex++;
         }
         currentPlayer = players.get(currentPlayerIndex);
     }
 
     /**
      * @brief Añade al log que el jugador ganó el combate.
      */
     private void logPlayerWon() {
         log += "El jugador ha ganado el combate!\n";
     }
 
     /**
      * @brief Añade al log que el monstruo ganó el combate.
      */
     private void logMonsterWon() {
         log += "El monstruo ha ganado el combate!\n";
     }
  
     /**
      * @brief Añade al log que el jugador resucitó.
      */
     private void logResurrected() {
         log += "El jugador ha resucitado!\n";
     }
 
     /**
      * @brief Añade al log que el jugador perdió su turno por estar muerto.
      */
     private void logPlayerSkipTurn() {
         log += "El jugador ha perdido el turno por estar muerto!\n";
     }
 
     /**
      * @brief Añade al log que el jugador no siguió las instrucciones.
      */
     private void logPlayerNoOrders() {
         log += "El jugador no ha seguido las instrucciones del jugador humano!\n";
     }
 
     /**
      * @brief Añade al log que no había monstruo en la celda o no se pudo mover.
      */
     private void logNoMonster() {
         log += "El jugador se ha movido a una celda vacía o no ha sido posible moverse!\n";
     }
 
     /**
      * @brief Añade al log la cantidad de rondas del combate.
      * @param rounds Rondas ejecutadas.
      * @param max Rondas máximas permitidas.
      */
     private void logRounds(int rounds, int max) {
         log += "Se han producido un total de "
                 + rounds + " de un máximo de " + max + " rondas\n";
     }
 }
 