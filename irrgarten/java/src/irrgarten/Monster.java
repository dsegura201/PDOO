/**
 * @file Monster.java
 * 
 * @brief Clase que representa un monstruo dentro del juego.
 */

package irrgarten;

/**
 * @class Monster
 * @brief Representa un enemigo del juego con atributos de combate y posición.
 */
public class Monster {

    private static final int INITIAL_HEALTH = 5; /**< Salud inicial del monstruo */
    private String name; /**< Nombre del monstruo */
    private float intelligence; /**< Inteligencia del monstruo (defensa) */
    private float strength; /**< Fuerza del monstruo (ataque) */
    private float health; /**< Salud actual del monstruo */
    private int row; /**< Fila del monstruo en el laberinto */
    private int col; /**< Columna del monstruo en el laberinto */

    /**
     * @brief Constructor de Monster.
     * 
     * @param name         Nombre del monstruo.
     * @param intelligence Nivel de inteligencia.
     * @param strength     Nivel de fuerza.
     */
    public Monster(String name, float intelligence, float strength) {
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
        this.row = -1;
        this.col = -1;
    }

    /**
     * @brief Indica si el monstruo está muerto.
     * 
     * @return Verdadero si la salud es menor o igual a 0.
     */
    public boolean dead() {
        return health <= 0;
    }

    /**
     * @brief Calcula el valor de ataque del monstruo.
     * 
     * @return Valor de ataque basado en la fuerza.
     */
    public float attack() {
        return Dice.intensity(strength);
    }

    /**
     * @brief Establece la posición del monstruo en el laberinto.
     * 
     * @param row Fila.
     * @param col Columna.
     */
    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * @brief Reduce la salud del monstruo en una unidad.
     *        Método privado que simula que el monstruo ha recibido daño.
     */
    private void gotWounded() {
        health--;
    }

    /**
     * @brief Defiende al monstruo de un ataque recibido.
     * 
     * @param receivedAttack Valor del ataque recibido.
     * @return Verdadero si el monstruo muere como resultado del ataque.
     */
    public boolean defend(float receivedAttack) {
        boolean isDead = dead();
        if (!isDead) {
            float defensiveEnergy = Dice.intensity(intelligence);
            if (defensiveEnergy < receivedAttack) {
                gotWounded();
                isDead = dead();
            }
        }
        return isDead;
    }

    /**
     * @brief Devuelve una representación textual del monstruo.
     * 
     * @return Cadena con los atributos del monstruo.
     */
    public String toString() {
        return "Nombre: " + name +
                " Inteligencia: " + intelligence +
                " Fuerza: " + strength +
                " Salud: " + health +
                " Fila: " + row +
                " Columna: " + col + "\n";
    }
}
