/**
 * @file CombatElement.java
 * @brief Clase abstracta para representar un elemento de combate en el juego Irrgarten.
 *
 * Este archivo contiene la clase abstracta CombatElement que define la estructura y comportamiento
 * de un elemento de combate genérico.
 */

 package irrgarten;

 /**
  * @class CombatElement
  * @brief Clase abstracta que representa un elemento de combate.
  *
  * La clase CombatElement proporciona métodos para producir efectos de combate y descartar el elemento
  * cuando se ha agotado su uso.
  */
 public abstract class CombatElement {
  
   private float effect; /**< Efecto del elemento de combate */
   private int uses;     /**< Número de usos restantes del elemento de combate */
 
   /**
    * @brief Constructor de la clase CombatElement.
    *
    * Inicializa una nueva instancia de CombatElement con un efecto y un número de usos.
    *
    * @param effect Efecto del elemento de combate.
    * @param uses Número de usos restantes del elemento de combate.
    */
   public CombatElement(float effect, int uses) {
     this.effect = effect;
     this.uses = uses;
   }
 
   /**
    * @brief Produce el efecto del elemento de combate.
    *
    * Si el elemento tiene usos restantes, reduce los usos y devuelve el efecto del elemento.
    * Si el elemento no tiene usos restantes, devuelve 0.
    *
    * @return El efecto del elemento de combate.
    */
   protected float produceEffect() {
     if (uses > 0) {
       uses--;
       return effect;
     } else {
       return 0;
     }
   }
 
   /**
    * @brief Descarta el elemento de combate.
    *
    * Utiliza un dado para determinar si el elemento se descarta o no, dependiendo de los usos restantes.
    *
    * @return true si el elemento se descarta, false en caso contrario.
    */
   public boolean discard() {
     return Dice.discardElement(uses);
   }
 
   /**
    * @brief Devuelve una representación de cadena del elemento de combate.
    *
    * @return Una cadena que representa el efecto y los usos del elemento de combate.
    */
   @Override
   public String toString() {
     return effect + ", " + uses;
   }
 } 