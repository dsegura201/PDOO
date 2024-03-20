
package irrgarten;

/**
 * @brief Clase que representa un monstruo en el juego.
 */
public class Monster {
 
    private static final int INITIAL_HEALTH = 5; /**< Salud inicial del monstruo. */
    private String name; /**< Nombre del monstruo. */
    private float intelligence; /**< Inteligencia del monstruo. */
    private float strength; /**< Fuerza del monstruo. */
    private float health; /**< Salud actual del monstruo. */
    private int row; /**< Fila en la que se encuentra el monstruo. */
    private int col; /**< Columna en la que se encuentra el monstruo. */
 
    /**
     * @brief Constructor de la clase Monster.
     * @param name Nombre del monstruo.
     * @param intelligence Inteligencia del monstruo.
     * @param strength Fuerza del monstruo.
     */
    public Monster(String name, float intelligence, float strength) {
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
    } 

    /**
     * @brief Verifica si el monstruo está muerto.
     * @return true si el monstruo está muerto, false en caso contrario.
     */
    public boolean dead() {
        return health <= 0;
    } 

    /**
     * @brief Realiza un ataque.
     * @return La intensidad del ataque.
     */
    public float attack() {
        return Dice.intensity(strength);
    }
  
    /**
     * @brief Establece la posición del monstruo en el laberinto.
     * @param row Fila en la que se encuentra el monstruo.
     * @param col Columna en la que se encuentra el monstruo.
     */
    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * @brief Devuelve la fila del monstruo en el laberinto.
     */
    public int getRow () {
        return row;
    }

    /**
     * @brief Devuelve la columna del monstruo en el laberinto.
     */
    public int getCol () {
        return col;
    }
    
    /**
     * @brief Representación del monstruo en forma de cadena.
     * @return Cadena que representa el monstruo.
     */
    public String toString() {
        String str = "";
        str += "Nombre: " + name + " , ";
        str += "Inteligencia: " + intelligence + " , ";
        str += "Fuerza: " + strength + " , ";
        str += "Salud: " + health;
        str += "\n";
        return str;
    }

    /**
     * @brief El monstruo recibe un golpe.
     */
    public void gotWounded() {
        --health;
    }

    /**
     * @brief El monstruo se defiende de un ataque recibido.
     * @param receivedAttack El ataque recibido.
     * @return true si el monstruo se defiende con éxito, 
     * false en caso contrario.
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
}