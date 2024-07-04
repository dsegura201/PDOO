/**
 * @file Player.java
 * @brief Contiene la definición de la clase Player.
 */

package irrgarten;

import java.util.ArrayList;

/**
 * @brief Clase que representa un jugador en el juego.
 */
public class Player extends LabyrinthCharacter {
    private static final int MAX_WEAPONS = 2; /// < Máximo número de armas que puede tener el jugador. 
    private static final int MAX_SHIELDS = 3; /// < Máximo número de escudos que puede tener el jugador.
    private static final int INITIAL_HEALTH = 10; /// < Salud inicial del jugador. 
    private static final int HITS2LOSE = 3; /// < Número de golpes consecutivos para perder el juego. 
    private char number; /// < Número de identificación del jugador. 
    private int consecutiveHITS = 0; /// < Golpes consecutivos recibidos por el jugador. 
    private ArrayList<Shield> shields; /// < Lista de escudos del jugador. 
    private ArrayList<Weapon> weapons; /// < Lista de armas del jugador. 
 
    private CardDeckShield carDeckShield;
    private CardDeckWeapon carDeckWeapon;
    private boolean usado = false;

    public boolean getUsado() {
        return usado;
    }

    public void setUsado() {
        usado = true;
    }

    public void quitWeapons() {
        weapons.clear();
    }

    public boolean hasWeapon() {
        return (weapons.size() >= 1);
    }

    /**
     * @brief Constructor de la clase Player.
     * @param number Número de identificación del jugador.
     * @param intelligence Inteligencia del jugador.
     * @param strength Fuerza del jugador.
     */
    public Player(char number, float intelligence, float strength) {
        super("Player #" + number, intelligence, strength, INITIAL_HEALTH);
        this.number = number;
        shields = new ArrayList<>();
        weapons = new ArrayList<>();
        carDeckShield = new CardDeckShield();
        carDeckWeapon = new CardDeckWeapon();
    } 

    public Player (Player other) {
        super(other);
        number = other.number;
        shields = other.shields;
        weapons = other.weapons;
        carDeckShield = other.carDeckShield;
        carDeckWeapon = other.carDeckWeapon;
    }

    /**
     * @brief Resucita al jugador, restaurando su salud 
     * y reiniciando sus escudos y armas.
     */
    public void resurrect() {
        setHealth(INITIAL_HEALTH);
        shields = new ArrayList<>();
        weapons = new ArrayList<>();
        consecutiveHITS = 0;
    } 

    /**
     * @brief Obtiene el número de identificación del jugador.
     * @return El número de identificación del jugador.
     */
    public char getNumber() {
        return number;
    }

    /**
     * @brief Realiza un movimiento en el laberinto.
     * @param direction Dirección en la que moverse.
     * @param validMoves Movimientos válidos disponibles.
     * @return La dirección en la que se movió el jugador.
     */
    public Directions move(Directions direction, ArrayList<Directions> validMoves) {
        int size = validMoves.size();
        boolean contained = validMoves.contains(direction);
        if (size > 0 && !contained) {
            Directions firstElement = validMoves.get(0);
            return firstElement;
        }
        else 
            return direction;
    }
 
    /**
     * @brief Realiza un ataque.
     * @return La intensidad del ataque.
     */
    @Override
    public float attack() {
        return getStrength() + sumWeapons();
    }
    
    /**
     * @brief El jugador se defiende de un ataque recibido.
     * @param receivedAttack El ataque recibido.
     * @return true si el jugador se defiende con éxito, 
     * false en caso contrario.
     */
    @Override
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }
    
    /**
     * @brief Recibe una recompensa.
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
            receiveShields(snew);
        }
        int extraHealth = Dice.healthReward();
        setHealth(getHealth() + extraHealth);
    }
    
    /**
     * @brief Representación del jugador en forma de cadena.
     * @return Cadena que representa al jugador.
     */
    @Override
    public String toString() {
        return super.toString() + "\n" + weapons.toString() + "\n" + shields.toString() + "\n";
    }
        
    /**
     * @brief Recibe un arma y la gestiona según las reglas del juego.
     * @param w Arma recibida.
     */
    private void receiveWeapon(Weapon w) {
        for (int i = 0; i < weapons.size(); i++) {
            Weapon wi = weapons.get(i);
            boolean discard = wi.discard();
            if (discard)
                weapons.remove(wi);
        }
        int size = weapons.size();
        if (size < MAX_WEAPONS)
            weapons.add(w);
    }

    /**
     * @brief Recibe un escudo y lo gestiona según las reglas del juego.
     * @param s Escudo recibido.
     */
    private void receiveShields(Shield s) {
        for (int i = 0; i < shields.size(); i++) {
            Shield si = shields.get(i);
            boolean discard = si.discard();
            if (discard) 
                shields.remove(si);
        }
        int size = shields.size();
            if (size < MAX_SHIELDS) 
                shields.add(s);
    }

    /**
     * @brief Crea un nuevo objeto de tipo Weapon con valores aleatorios.
     * @return Nuevo objeto de tipo Weapon.
     */
    private Weapon newWeapon() {
        return carDeckWeapon.nextCard();
    }
 
    /**
     * @brief Crea un nuevo objeto de tipo Shield con valores aleatorios.
     * @return Nuevo objeto de tipo Shield.
     */
    private Shield newShield() {
        return carDeckShield.nextCard();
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
     * @brief Gestiona el golpe recibido por el personaje.
     * @param receivedAttack Valor del ataque recibido.
     * @return Indica si el personaje perdió el juego después del golpe.
     */
    private boolean manageHit(float receivedAttack) {
        float defense = defensiveEnergy();
        if (defense < receivedAttack) {
            gotWounded();
            inConquested();
        }
        else 
            resetHits();
        boolean lose;
        if ((consecutiveHITS == HITS2LOSE) || dead()) {
            resetHits();
            lose = true;
        }
        else 
            lose = false;
        return lose;
    }
    
    /**
     * @brief Calcula la energía defensiva del personaje.
     * @return Energía defensiva del personaje.
     */
    protected float defensiveEnergy () {
        return getIntelligence() + sumShields(); 
    }
 
    /**
     * @brief Reinicia el contador de golpes consecutivos 
     * recibidos por el personaje.
     */
    private void resetHits() {
        consecutiveHITS = 0;
    }

    /**
     * @brief Incrementa el contador de golpes consecutivos r
     * ecibidos por el personaje.
     */
    private void inConquested() {
        consecutiveHITS += 1;
    }

    /**
     * @brief Elimina todas las armas del inventario del jugador.
     *
     * Este método limpia toda la lista de armas, eliminando efectivamente
     * todas las armas del inventario del jugador. 
     */
    public void quitWeapon() {
        weapons.clear();
        //weapons.remove(weapons.size() - 1);
    }
}
