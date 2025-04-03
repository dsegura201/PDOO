
/**
 * @file Weapon.java
 * @brief Contiene la definición de la clase Weapon.
 */

package irrgarten;

public class Weapon {

    private float power;  /**< Potencia del arma */
    private int uses;     /**< Número de usos restantes del arma */
 
    /**
     * Constructor para inicializar el arma con su potencia y número de usos.
     * 
     * @param power Potencia del arma.
     * @param uses Número de usos del arma.
     */
    public Weapon(float power, int uses) {
        this.power = power;
        this.uses = uses;
    }

    /**
     * Método para realizar un ataque con el arma.
     * Si el arma tiene usos restantes, disminuye su número de usos y devuelve
     * el valor de la potencia del arma. Si no tiene usos restantes, devuelve 0.
     * 
     * @return La potencia del ataque si el arma tiene usos restantes, 
     * o 0 si no tiene.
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
     * Método que indice si se descarta el arma en función de sus usos.
     * 
     * @return devuelve true o flase si es descartada o no.
     */
    public boolean discard() {
        return Dice.discardElement(this.uses);
    }
    
    /**
     * Método para representar el objeto `Weapon` como un string.
     * 
     * @return Una cadena que representa el arma con su potencia 
     * y usos restantes.
     */
    public String toString() {
        return "W[" + power + ", " + uses + "]";   
    }
}