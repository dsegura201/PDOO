/**
 * @file TextUI.java
 * @brief Implementación de una interfaz de usuario basada en texto para el juego Irrgarten.
 *
 * Este archivo contiene la clase TextUI que proporciona métodos para interactuar con el usuario
 * a través de la consola.
 */

 package irrgarten.UI;

 import irrgarten.Directions;
 import irrgarten.GameState;
 import java.util.Scanner;
 
 /**
  * @class TextUI
  * @brief Clase que representa la interfaz de usuario basada en texto.
  *
  * La clase TextUI permite a los jugadores ingresar sus movimientos y muestra el estado del juego
  * en la consola.
  */
 public class TextUI {
     private static Scanner in = new Scanner(System.in); /**< Scanner para leer la entrada del usuario */
 
     /**
      * @brief Lee un carácter de la entrada del usuario.
      *
      * @return El primer carácter de la línea ingresada por el usuario.
      */
     private char readChar() {
         String s = in.nextLine();
         return s.charAt(0);
     }
 
     /**
      * @brief Solicita al usuario la dirección del próximo movimiento.
      *
      * Este método pide al usuario que ingrese una dirección (w, a, s, d) para moverse
      * en el laberinto. Se repetirá hasta que se ingrese una dirección válida.
      *
      * @return La dirección ingresada por el usuario.
      */
     public Directions nextMove() {
         System.out.print("Where? ");
         Directions direction = Directions.DOWN;
         boolean gotInput = false;
         while (!gotInput) {
             char c = readChar();
             switch (c) {
                 case 'w':
                     System.out.print(" UP\n");
                     direction = Directions.UP;
                     gotInput = true;
                     break;
                 case 's':
                     System.out.print(" DOWN\n");
                     direction = Directions.DOWN;
                     gotInput = true;
                     break;
                 case 'd':
                     System.out.print("RIGHT\n");
                     direction = Directions.RIGHT;
                     gotInput = true;
                     break;
                 case 'a':
                     System.out.print(" LEFT\n");
                     direction = Directions.LEFT;
                     gotInput = true;
                     break;
             }
         }
         return direction;
     }
 
     /**
      * @brief Muestra el estado actual del juego.
      *
      * Este método imprime en la consola el estado del juego, incluyendo el laberinto,
      * los jugadores, los monstruos, el registro de acciones, y el jugador actual.
      *
      * @param gameState El estado actual del juego.
      */
     public void showGame(GameState gameState) {
         System.out.println(gameState.getLabyrinth() + "\n" + gameState.getPlayers() + "\n"
                 + gameState.getMonsters() + "\n" + gameState.getLog() + "\n" + 
                 gameState.getCurrentPlayer());
     }
 } 