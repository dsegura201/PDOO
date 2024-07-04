/**
 * @file Shield.java
 * @brief Contiene la definición de la clase Shield.
 */

package irrgarten;

/**
 * Clase que representa un escudo en el juego.
 */
public class Shield extends CombatElement {
    /**
     * Constructor de la clase Shield.
     * @param protection Nivel de protección del escudo.
     * @param uses Usos restantes del escudo.
     */
    public Shield(float protection, int uses) {
        super(protection, uses);           
    }

    /**
     * Método para proteger al jugador.
     * @return La protección del escudo si hay usos restantes, 
     * 0 en caso contrario.
     */
    public float protect() {
        return produceEffect();       
    }
    
    /**
     * Método para representar el estado del objeto como cadena de caracteres.
     * @return Una cadena formateada que representa el estado del objeto.
     */
    @Override
    public String toString() {
        return "S[" + super.toString() + "]" + ",";
    }
}
