/**
 * @file CardDeckShield.java
 * @brief Implementación de un mazo de cartas específicas para escudos en el juego Irrgarten.
 *
 * Este archivo contiene la clase CardDeckShield que hereda de CarDeck y añade cartas de tipo Shield.
 */

 package irrgarten;

 /**
  * @class CardDeckShield
  * @brief Clase que representa un mazo de cartas de tipo Shield.
  *
  * La clase CardDeckShield extiende CarDeck para manejar cartas específicas de tipo Shield. Se encarga
  * de agregar cartas de escudo al mazo.
  */
 public class CardDeckShield extends CarDeck<Shield> {
 
     /**
      * @brief Método para agregar cartas de tipo Shield al mazo.
      *
      * Este método agrega una cantidad fija de cartas de Shield al mazo, inicializando cada carta
      * con un poder de escudo y un número de usos restantes generados aleatoriamente.
      */
     @Override
     protected void addCards() {
         final int N = 14; /**< Número de cartas de escudo a agregar al mazo */
         for (int i = 0; i < N; i++) {
             Shield escudo = new Shield(Dice.shieldPower(), Dice.usesLeft());
             addCard(escudo);
         }
     }
 } 