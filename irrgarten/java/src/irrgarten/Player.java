/**
 * @file Player.java
 * 
 * @brief Clase que representa un jugador dentro del juego Irrgarten.
 */

package irrgarten;

import java.util.ArrayList;

/**
 * @class Player
 * @brief Representa un jugador con atributos de combate, posición, y equipo.
 */
public class Player {

    private static final int MAX_WEAPONS = 2; /**< Número máximo de armas que puede portar */
     private static final int MAX_SHIELDS = 3; /**< Número máximo de escudos que puede portar */
     private static final int INITIAL_HEALTH = 10; /**< Salud inicial del jugador */
     private static final int HITS2LOSE = 3; /**< Golpes consecutivos que provocan pérdida */
     private static final int INVALID_POS = -1; /**< Valor para posición inválida */
 
     private String name; /**< Nombre del jugador */
     private char number; /**< Identificador del jugador */
     private float intelligence; /**< Nivel de inteligencia del jugador */
     private float strength; /**< Nivel de fuerza del jugador */
     private float health; /**< Salud actual del jugador */
     private int row; /**< Fila en el laberinto */
     private int col; /**< Columna en el laberinto */
     private int consecutiveHits; /**< Golpes consecutivos recibidos */
 
     private ArrayList<Shield> shields; /**< Lista de escudos en posesión */
     private ArrayList<Weapon> weapons; /**< Lista de armas en posesión */

    /**
     * @brief Constructor de Player.
     * 
     * @param number       Identificador del jugador.
     * @param intelligence Nivel de inteligencia.
     * @param strength     Nivel de fuerza.
     */
    public Player(char number, float intelligence, float strength) {
        this.number = number;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
        this.name = "Player #" + number;
        this.row = INVALID_POS;
        this.col = INVALID_POS;
        this.consecutiveHits = 0;
        this.shields = new ArrayList<>();
        this.weapons = new ArrayList<>();
    }

    /**
     * @brief Restaura el estado del jugador tras resucitar.
     */
    public void resurrect() {
        shields.clear();
        weapons.clear();
        health = INITIAL_HEALTH;
        resetHits();
    }

    /**
     * @brief Obtiene la fila actual del jugador.
     * @return Fila.
     */
    public int getRow() {
        return row;
    }

     /**
     * @brief Obtiene la columna actual del jugador.
     * @return Columna.
     */
    public int getCol() {
        return col;
    }

    /**
     * @brief Obtiene el identificador del jugador.
     * @return Número de jugador.
     */
    public char getNumber() {
        return number;
    }

    /**
     * @brief Establece la posición del jugador.
     * 
     * @param row Fila.
     * @param col Columna.
     */
    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * @brief Indica si el jugador ha muerto.
     * @return Verdadero si la salud es 0 o menor.
     */
    public boolean dead() {
        return health <= 0;
    }

    /**
     * @brief Determina el movimiento del jugador.
     * 
     * @param direction Dirección deseada.
     * @param validMoves Lista de movimientos válidos.
     * @return Dirección que se usará realmente.
     */
    public Directions move(Directions direction, ArrayList<Directions> validMoves) {
        int size = validMoves.size();
        boolean contained = validMoves.contains(direction);
        Directions firstElement;
        if (size > 0 && !contained) {
            firstElement = validMoves.get(0);
        } else {
            firstElement = direction;
        }
        return firstElement;
    }

    /**
     * @brief Calcula el poder de ataque total del jugador.
     * @return Valor de ataque.
     */
    public float attack() {
        return strength + sumWeapons();
    }

    /**
     * @brief Defiende al jugador de un ataque recibido.
     * @param receivedAttack Ataque recibido.
     * @return Verdadero si el jugador pierde por el ataque.
     */
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }

    /**
     * @brief Recibe una nueva arma, descartando las inútiles si es necesario.
     * @param w Arma nueva.
     */
    private void receiveWeapon(Weapon w) {
        for (int i = 0; i < weapons.size(); i++) {
            Weapon wi = weapons.get(i);
            boolean discard = wi.discard();
            if (discard) {
                weapons.remove(wi);
            }
        }
        int size = weapons.size();
        if (size < MAX_WEAPONS) {
            weapons.add(w);
        }
    }

    /**
     * @brief Recibe un nuevo escudo, descartando los inservibles si es necesario.
     * @param s Escudo nuevo.
     */
    private void receiveShield(Shield s) {
        for (int i = 0; i < shields.size(); i++) {
            Shield si = shields.get(i);
            boolean discard = si.discard();
            if (discard) {
                shields.remove(si);
            }
        }
        int size = shields.size();
        if (size < MAX_SHIELDS) {
            shields.add(s);
        }
    }

    /**
     * @brief Recibe una recompensa aleatoria de armas, escudos y salud.
     */
    public void receiveReward() {
        int wReward = Dice.weaponsReward();
        int sReward = Dice.shieldsReward();
        for (int i = 0; i < wReward; i++) {
            Weapon wnew = newWeapon();
            receiveWeapon(wnew);
        }
        for (int i = 0; i < sReward; i++) {
            Shield snew = newShield();
            receiveShield(snew);
        }
        int extraHealth = Dice.healthReward();
        health += extraHealth;
    }

    /**
     * @brief Gestiona el resultado de recibir un ataque.
     * 
     * @param receivedAttack Valor del ataque recibido.
     * @return Verdadero si el jugador pierde por el ataque.
     */
    private boolean manageHit(float receivedAttack) {
        float defense = defensiveEnergy();
        boolean lose = false;
        boolean dead = dead();
        if (defense < receivedAttack) {
            gotWounded();
            incConsecutiveHits();
        } else {
            resetHits();
        }
        if (consecutiveHits == HITS2LOSE || dead) {
            resetHits();
            lose = true;
        }
        return lose;
    }

    /**
     * @brief Crea una nueva arma aleatoria.
     * @return Instancia de Weapon.
     */
    private Weapon newWeapon() {
        Weapon w = new Weapon(Dice.weaponPower(), Dice.usesLeft());
        return w;
    }

    /**
     * @brief Crea un nuevo escudo aleatorio.
     * @return Instancia de Shield.
     */
    private Shield newShield() {
        return new Shield(Dice.shieldPower(), Dice.usesLeft());
    }

    /**
     * @brief Calcula la energía defensiva total del jugador.
     * @return Energía defensiva.
     */
    private float defensiveEnergy() {
        return intelligence + sumShields();
    }

    /**
     * @brief Reinicia el contador de golpes consecutivos.
     */
    private void resetHits() {
        consecutiveHits = 0;
    }

    /**
     * @brief Resta un punto de salud al jugador.
     */
    private void gotWounded() {
        health--;
    }

    /**
     * @brief Incrementa el contador de golpes consecutivos.
     */
    private void incConsecutiveHits() {
        consecutiveHits++;
    }

    /**
     * @brief Suma el poder de todas las armas del jugador.
     * @return Suma de poder ofensivo.
     */
    private float sumWeapons() {
        float sum = 0.0f;
        for (int i = 0; i < weapons.size(); i++)
            sum += weapons.get(i).attack();
        return sum;
    }

    /**
     * @brief Suma la protección total de los escudos del jugador.
     * @return Suma de poder defensivo.
     */
    private float sumShields() {
        float sum = 0.0f;
        for (int i = 0; i < shields.size(); i++)
            sum += shields.get(i).protect();
        return sum;
    }

    /**
     * @brief Representación textual del jugador.
     * @return Cadena con todos los datos del jugador.
     */
    public String toString() {
        String armas = "";
        String escudos = "";
        for (int i = 0; i < weapons.size(); i++) {
            armas += weapons.get(i).toString();
        }
        for (int i = 0; i < shields.size(); i++) {
            escudos += shields.get(i).toString();
        }
        return "Nombre: " + name +
                ", Fuerza: " + strength +
                ", Inteligencia: " + intelligence +
                ", Salud: " + health +
                ", Armas: " + armas +
                ", Escudos: " + escudos + "\n";
    }
}