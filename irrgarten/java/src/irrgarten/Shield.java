
/**
 * @file Shield.java
 * @brief Contiene la definición de la clase Shield.
 */

package irrgarten;

public class Shield {
 
    private float protection;  /**< Protección del escudo */
    private int uses;          /**< Número de usos restantes del escudo */

    /**
     * Constructor para inicializar el escudo con su nivel de protección 
     * y número de usos.
     * 
     * @param protection Nivel de protección del escudo.
     * @param uses Número de usos del escudo.
     */
    public Shield(float protection, int uses) {
        this.protection = protection;
        this.uses = uses;
    }

    /**
     * Método para activar el escudo y proteger al jugador.
     * Si el escudo tiene usos restantes, disminuye su número de usos 
     * y devuelve el valor de la protección. 
     * Si no tiene usos restantes, devuelve 0.
     * 
     * @return El valor de la protección si el escudo tiene usos restantes, 
     * o 0 si no tiene.
     */
    public float protect() {
        if (uses > 0) {
            uses--;  
            return protection;  
        } else {
            return 0;  
        }
    }
    
    /**
     * Método que indice si se descarta el escudo en función de sus usos.
     * 
     * @return devuelve true o flase si es descartado o no.
     */
    public boolean discard() {
        return Dice.discardElement(this.uses);
    }

    /**
     * Método para representar el objeto `Shield` como un string.
     * 
     * @return Una cadena que representa el escudo con su nivel de protección 
     * y usos restantes.
     */
    public String toString() {
        return "S[" + protection + ", " + uses + "]";  
    }
}