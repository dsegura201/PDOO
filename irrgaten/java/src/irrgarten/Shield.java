
package irrgarten;

/**
 * Clase que representa un escudo en el juego.
 */
public class Shield {
    
    private float protection; /**< Nivel de protección del escudo */
    private int uses;         /**< Usos restantes del escudo */

    /**
     * Constructor de la clase Shield.
     * @param protection Nivel de protección del escudo.
     * @param uses Usos restantes del escudo.
     */
    public Shield(float protection, int uses) {
        this.protection = protection; 
        this.uses = uses;             
    }

    /**
     * Método para proteger al jugador.
     * @return La protección del escudo si hay usos restantes, 0 en caso contrario.
     */
    public float protect() {
        if (uses > 0) {
            uses--;            
            return protection;  
        } else {
            return 0;          
        }
    }



    // posible a cambiar!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    /**
     * Método para decidir si el escudo debe ser descartado.
     * @return Verdadero si el escudo debe ser descartado, falso en caso contrario.
     */
    public boolean discard() {
        return Dice.discardElement(uses);  
    }

    /**
     * Método para representar el estado del objeto como cadena de caracteres.
     * @return Una cadena formateada que representa el estado del objeto.
     */
    public String toString() {
        return "S[" + protection + ", " + uses + "]";  
    }
}