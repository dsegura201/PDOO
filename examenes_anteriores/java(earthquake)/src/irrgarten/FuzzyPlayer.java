/**
 * @file FuzzyPlayer.java
 * @brief Clase que representa un jugador con comportamiento difuso en el juego Irrgarten.
 *
 * Este archivo contiene la clase FuzzyPlayer que hereda de Player y representa un jugador
 * con comportamiento difuso en el juego.
 */

 package irrgarten;

 import java.util.ArrayList;
 
 /**
  * @class FuzzyPlayer
  * @brief Clase que representa un jugador con comportamiento difuso.
  *
  * La clase FuzzyPlayer extiende la clase Player para representar un jugador con comportamiento
  * difuso en el juego Irrgarten. Sobrescribe algunos métodos para definir su comportamiento.
  */
 public class FuzzyPlayer extends Player {
 
     /**
      * @brief Constructor de la clase FuzzyPlayer.
      *
      * Crea una instancia de FuzzyPlayer a partir de otro jugador.
      *
      * @param other El jugador a partir del cual se crea esta instancia.
      */
     public FuzzyPlayer(Player other) {
         super(other);
     }
   
     /**
      * @brief Método para mover al jugador con comportamiento difuso.
      *
      * Este método utiliza la dirección deseada y la lista de movimientos válidos para determinar
      * el siguiente movimiento del jugador con un comportamiento difuso basado en su inteligencia.
      *
      * @param direction La dirección deseada.
      * @param validMoves Lista de movimientos válidos.
      * @return La dirección seleccionada para el movimiento.
      */
     @Override
     public Directions move(Directions direction, ArrayList<Directions> validMoves) {
         Directions dir = super.move(direction, validMoves);
         return Dice.nextStep(dir, validMoves, getIntelligence());
     }
  
     /**
      * @brief Método para calcular la fuerza de ataque del jugador con comportamiento difuso.
      *
      * Este método calcula la fuerza de ataque del jugador con comportamiento difuso,
      * considerando la intensidad de su fuerza y el poder de sus armas.
      *
      * @return La fuerza de ataque calculada.
      */
     @Override
     public float attack () {
         return Dice.intensity(getStrength()) + sumWeapons();
     }
 
     /**
      * @brief Método para calcular la energía defensiva del jugador con comportamiento difuso.
      *
      * Este método calcula la energía defensiva del jugador con comportamiento difuso,
      * considerando la intensidad de su inteligencia y el poder de sus escudos.
      *
      * @return La energía defensiva calculada.
      */
     @Override
     protected float defensiveEnergy() {
         return Dice.intensity(getIntelligence()) + sumShields(); 
     }    
  
     /**
      * @brief Devuelve una representación de cadena del jugador con comportamiento difuso.
      *
      * @return Una cadena que representa al jugador con comportamiento difuso.
      */
     @Override
     public String toString() {
         return "Fuzzy: " + super.toString();
     }
 } 