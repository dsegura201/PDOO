/**
 * @file Weapon.java
 * @brief Contiene la definición de la clase Weapon.
 */

package irrgarten;

/**
 * Clase que representa un arma en el juego.
 */
public class Weapon extends CombatElement {
    /**
     * Constructor de la clase Weapon.
     * @param power Potencia del arma.
     * @param uses Usos restantes del arma.
     */
    public Weapon(float power, int uses) {
        super(power, uses); 
    }

    /**
     * Método para realizar un ataque.
     * @return La potencia del arma si hay usos restantes, 0 en caso contrario.
     */
    public float attack() {
        return produceEffect();
    }
    
    /**
     * Método para representar el estado del objeto como cadena de caracteres.
     * @return Una cadena formateada que representa el estado del objeto.
     */
    @Override
    public String toString() {
        return "W[" + super.toString() + "]" + ",";
    }
}
