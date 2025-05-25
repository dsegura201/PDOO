
/**
 * @file Shield.java
 * @brief Contiene la definición de la clase Shield.
 */

package irrgarten;

public class Shield extends CombatElement { 
 
    /**
     * Constructor para inicializar el escudo con su nivel de protección 
     * y número de usos.
     * 
     * @param protection Nivel de protección del escudo.
     * @param uses Número de usos del escudo.
     */
    public Shield(float protection, int uses) {
        super(protection, uses);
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
        return produceEffect();
    }

    /**
     * Método para representar el objeto `Shield` como un string.
     * 
     * @return Una cadena que representa el escudo con su nivel de protección 
     * y usos restantes.
     */
    @Override
    public String toString() {
        return "S[" + super.toString() + "]" + ",";
    }
}