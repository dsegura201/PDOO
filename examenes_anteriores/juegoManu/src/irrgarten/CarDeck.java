/**
 * @file CarDeck.java
 * @brief Clase abstracta para representar un mazo de cartas en el juego Irrgarten.
 *
 * Este archivo contiene la clase abstracta CarDeck que define la estructura y comportamiento
 * de un mazo de cartas genérico.
 */

 package irrgarten;

 import java.util.ArrayList;
 import java.util.Collections;
 
 /**
  * @class CarDeck
  * @brief Clase abstracta que representa un mazo de cartas genérico.
  *
  * La clase CarDeck proporciona métodos para agregar cartas, obtener la siguiente carta del mazo,
  * y un método abstracto para definir cómo se agregan cartas al mazo.
  *
  * @tparam T Tipo de las cartas en el mazo.
  */
 public abstract class CarDeck<T> {
 
     private ArrayList<T> carDeck; /**< Lista de cartas en el mazo */
 
     /**
      * @brief Constructor de la clase CarDeck.
      *
      * Inicializa una nueva instancia de CarDeck con una lista vacía de cartas.
      */
     public CarDeck() {
         carDeck = new ArrayList<>();
     }
 
     /**
      * @brief Método abstracto para agregar cartas al mazo.
      *
      * Este método debe ser implementado por las clases derivadas para definir cómo se agregan
      * cartas específicas al mazo.
      */
     protected abstract void addCards();
 
     /**
      * @brief Agrega una carta al mazo.
      *
      * @param card La carta a agregar al mazo.
      */
     protected void addCard(T card) {
         carDeck.add(card);
     }
 
     /**
      * @brief Obtiene la siguiente carta del mazo.
      *
      * Si el mazo está vacío, se vuelven a agregar cartas y se barajan.
      *
      * @return La siguiente carta del mazo.
      */
     public T nextCard() {
         if (carDeck.isEmpty()) {
             addCards();
             Collections.shuffle(carDeck);
         }
         T card = carDeck.get(0);
         carDeck.remove(0);
         return card;
     }
 }
 