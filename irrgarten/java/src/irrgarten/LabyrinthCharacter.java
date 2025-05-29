
package irrgarten;

public abstract class LabyrinthCharacter {
 
    private String name;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;

    private static final int INVALID_POS = -1;

    public LabyrinthCharacter(String name, float intelligence, float strength, float health) {
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = health;
        this.row = INVALID_POS;
        this.col = INVALID_POS;
    }

    // !!!!!!!!!!!
    public LabyrinthCharacter(LabyrinthCharacter other) {
        this(other.name, other.intelligence, other.strength, other.health);
        this.row = other.row;
        this.col = other.col;
    }

    public boolean dead() {
        return health <= 0;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /**
     * @brief Obtiene la inteligencia del personaje.
     * @return La inteligencia del personaje.
     */
    protected float getIntelligence() {
        return intelligence;
    }

    /**
     * @brief Obtiene la fuerza del personaje.
     * @return La fuerza del personaje.
     */
    protected float getStrength() {
        return strength;
    }

    /**
     * @brief Obtiene la salud del personaje.
     * @return La salud del personaje.
     */
    protected float getHealth() {
        return health;
    }

    /**
     * @brief Establece la salud del personaje.
     * @param health La salud a establecer.
     */
    protected void setHealth(float health) {
        this.health = health;
    }

    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    protected void gotWounded() {
        health--;
    }

    /**
     * @brief Método abstracto que representa el ataque del personaje.
     * @return El valor del ataque realizado.
     */
    public abstract float attack();

    /**
     * @brief Método abstracto que representa la defensa del personaje.
     * @param attack El valor del ataque recibido.
     * @return True si el personaje se defiende correctamente, False de lo
     *         contrario.
     */
    public abstract boolean defend(float attack);

    /**
     * @brief Convierte el objeto LabyrinthCharacter a una cadena de caracteres.
     * @return Cadena que representa al objeto LabyrinthCharacter.
     */
    public String toString() {
        final String FORMAT = "%.6f";
        String toReturn=this.name+"["+"i:"+ String.format(FORMAT, this.intelligence) + ", s:"+String.format(FORMAT, this.strength);
        toReturn+=", h:"+String.format(FORMAT, this.health)+", p:("+this.row+", "+this.col+")]";
        
        return toReturn;
    }
}