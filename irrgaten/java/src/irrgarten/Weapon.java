
package irrgarten;

/**
 * Clase que representa un arma en el juego.
 */
public class Weapon {
    
    // Atributos de la clase Weapon
    private float power; /**< Potencia del arma */
    private int uses;    /**< Usos restantes del arma */

    /**
     * Constructor de la clase Weapon.
     * @param power Potencia del arma.
     * @param uses Usos restantes del arma.
     */
    public Weapon(float power, int uses) {
        this.power = power; 
        this.uses = uses;   
    }

    /**
     * Método para realizar un ataque.
     * @return La potencia del arma si hay usos restantes, 0 en caso contrario.
     */
    public float attack() {
        if (uses > 0) {
            uses--;       
            return power; 
        } else {
            return 0;     
        }
    }

    /**
     * Método para decidir si el arma debe ser descartada.
     * @return Verdadero si el arma debe ser descartada, falso en caso contrario.
     */
    public boolean discard() {
        return Dice.discardElement(uses);  
    }

    /**
     * Método para representar el estado del objeto como cadena de caracteres.
     * @return Una cadena formateada que representa el estado del objeto.
     */
    public String toString() {
        return "W[" + power + ", " + uses + "]";  
    }
}