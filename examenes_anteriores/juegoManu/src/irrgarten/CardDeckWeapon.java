/**
 * @file CardDeckWeapon.java
 * @brief Implementación de un mazo de cartas específicas para armas en el juego Irrgarten.
 *
 * Este archivo contiene la clase CardDeckWeapon que hereda de CarDeck y añade cartas de tipo Weapon.
 */

 package irrgarten;

 /**
  * @class CardDeckWeapon
  * @brief Clase que representa un mazo de cartas de tipo Weapon.
  *
  * La clase CardDeckWeapon extiende CarDeck para manejar cartas específicas de tipo Weapon. Se encarga
  * de agregar cartas de armas al mazo.
  */
 public class CardDeckWeapon extends CarDeck<Weapon> {
 
     /**
      * @brief Método para agregar cartas de tipo Weapon al mazo.
      *
      * Este método agrega una cantidad fija de cartas de Weapon al mazo, inicializando cada carta
      * con un poder de arma y un número de usos restantes generados aleatoriamente.
      */
     @Override
     protected void addCards() {
         final int N = 14; /**< Número de cartas de armas a agregar al mazo */
         for (int i = 0; i < N; i++) {
             Weapon arma = new Weapon(Dice.shieldPower(), Dice.usesLeft());
             addCard(arma);
         }
     }
 }
 