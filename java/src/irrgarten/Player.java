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
public class Player extends LabyrinthCharacter {

    private static final int MAX_WEAPONS = 2;
    private static final int MAX_SHIELDS = 3;
    private static final int INITIAL_HEALTH = 10;
    private static final int HITS2LOSE = 3;

    private char number;
    private int consecutiveHits;

    private ArrayList<Shield> shields;
    private ArrayList<Weapon> weapons;

    private CardDeckShield carDeckShield;
    private CardDeckWeapon carDeckWeapon;

    /**
     * @brief Constructor de Player.
     * 
     * @param number       Identificador del jugador.
     * @param intelligence Nivel de inteligencia.
     * @param strength     Nivel de fuerza.
     */
    public Player(char number, float intelligence, float strength) {
        super("Player #" + number, intelligence, strength, INITIAL_HEALTH);
        this.number = number;
        shields = new ArrayList<>();
        weapons = new ArrayList<>();

        carDeckShield = new CardDeckShield();
        carDeckWeapon = new CardDeckWeapon(); 
    }

    public Player(Player other) {
        super(other);
        this.number = other.number;
        this.weapons = other.weapons;
        this.shields = other.shields;
        this.carDeckShield = other.carDeckShield;
        this.carDeckWeapon = other.carDeckWeapon;
    }

    /**
     * @brief Restaura el estado del jugador tras resucitar.
     */
    public void resurrect() {
        shields.clear();
        weapons.clear();
        setHealth(INITIAL_HEALTH);
        resetHits();
    }

    /**
     * @brief Obtiene el identificador del jugador.
     * @return Número de jugador.
     */
    public char getNumber() {
        return number;
    }

    /**
     * @brief Determina el movimiento del jugador.
     * 
     * @param direction  Dirección deseada.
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
    @Override
    public float attack() {
        return getStrength() + sumWeapons();
    }

    /**
     * @brief Defiende al jugador de un ataque recibido.
     * @param receivedAttack Ataque recibido.
     * @return Verdadero si el jugador pierde por el ataque.
     */
    @Override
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
        setHealth(getHealth() + extraHealth);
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
        return carDeckWeapon.nextCard();
    }

    /**
     * @brief Crea un nuevo escudo aleatorio.
     * @return Instancia de Shield.
     */
    private Shield newShield() {
        return carDeckShield.nextCard();
    }

    /**
     * @brief Calcula la energía defensiva total del jugador.
     * @return Energía defensiva.
     */
    protected float defensiveEnergy() {
        return getIntelligence() + sumShields();
    }

    /**
     * @brief Reinicia el contador de golpes consecutivos.
     */
    private void resetHits() {
        consecutiveHits = 0;
    }

    /**
     * @brief Incrementa el contador de golpes consecutivos.
     */
    private void incConsecutiveHits() {
        consecutiveHits++;
    }

    /**
     * @brief Calcula la suma de los ataques de todas las armas del personaje.
     * @return Suma de los ataques de las armas.
     */
    protected float sumWeapons() {
        float sum = 0.0f;
        for (int i = 0; i < weapons.size(); i++)
            sum += weapons.get(i).attack();
        return sum;
    }

    /**
     * @brief Calcula la suma todos los escudos del personaje.
     * @return Suma de los escudos.
     */
    protected float sumShields() {
        float sum = 0.0f;
        for (int i = 0; i < shields.size(); i++)
            sum += shields.get(i).protect();
        return sum;
    }

    /**
     * @brief Representación textual del jugador.
     * @return Cadena con todos los datos del jugador.
     */
    @Override
    public String toString() {
        String armas = "";
        String escudos = "";
        for (int i = 0; i < weapons.size(); i++) {
            armas += weapons.get(i).toString();
        }
        for (int i = 0; i < shields.size(); i++) {
            escudos += shields.get(i).toString();
        }
        return super.toString() + "\n" +
           "Armas: " + armas + "\n" +
           "Escudos: " + escudos;
    }
}