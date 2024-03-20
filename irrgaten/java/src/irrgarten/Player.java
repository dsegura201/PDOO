
package irrgarten;

import java.util.ArrayList;

/**
 * @brief Clase que representa un jugador en el juego.
 */
public class Player {
   
    private static final int MAX_WEAPONS = 2; /**< Máximo número de armas que puede tener el jugador. */
    private static final int MAX_SHIELDS = 3; /**< Máximo número de escudos que puede tener el jugador. */
    private static final int INITIAL_HEALTH = 10; /**< Salud inicial del jugador. */
    private static final int HITS2LOSE = 3; /**< Número de golpes consecutivos para perder el juego. */
    private String name; /**< Nombre del jugador. */
    private char number; /**< Número de identificación del jugador. */
    private float intelligence; /**< Inteligencia del jugador. */
    private float strength; /**< Fuerza del jugador. */
    private float health; /**< Salud actual del jugador. */
    private int row; /**< Fila en la que se encuentra el jugador. */
    private int col; /**< Columna en la que se encuentra el jugador. */
    private int consecutiveHITS = 0; /**< Golpes consecutivos recibidos por el jugador. */
    private ArrayList<Shield> shields; /**< Lista de escudos del jugador. */
    private ArrayList<Weapon> weapons; /**< Lista de armas del jugador. */
 
    /**
     * @brief Constructor de la clase Player.
     * @param number Número de identificación del jugador.
     * @param intelligence Inteligencia del jugador.
     * @param strength Fuerza del jugador.
     */
    public Player(char number, float intelligence, float strength) {
        this.number = number;
        this.intelligence = intelligence;
        this.strength = strength;
        this.name = "Jugador #" + number;
        shields = new ArrayList<>();
        weapons = new ArrayList<>();
        health = INITIAL_HEALTH;
    } 

    /**
     * @brief Resucita al jugador, restaurando su salud 
     * y reiniciando sus escudos y armas.
     */
    public void resurrect() {
        this.health = INITIAL_HEALTH;
        shields = new ArrayList<>();
        weapons = new ArrayList<>();
        consecutiveHITS = 0;
    } 

    /**
     * @brief Obtiene la fila en la que se encuentra el jugador.
     * @return La fila del jugador.
     */
    public int getRow() {
        return row;
    }

    /**
     * @brief Obtiene la columna en la que se encuentra el jugador.
     * @return La columna del jugador.
     */
    public int getCol() {
        return col;
    }

    /**
     * @brief Obtiene el número de identificación del jugador.
     * @return El número de identificación del jugador.
     */
    public char getNumber() {
        return number;
    }

    /**
     * @brief Establece la posición del jugador en el laberinto.
     * @param row Fila en la que se encuentra el jugador.
     * @param col Columna en la que se encuentra el jugador.
     */
    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * @brief Verifica si el jugador está muerto.
     * @return true si el jugador está muerto, 
     * false en caso contrario.
     */
    public boolean dead() {
        return health <= 0;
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
    public float attack() {
        return strength + sumWeapons();
    }
    
    /**
     * @brief El jugador se defiende de un ataque recibido.
     * @param receivedAttack El ataque recibido.
     * @return true si el jugador se defiende con éxito, 
     * false en caso contrario.
     */
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }
    
    /**
     * @brief Recibe una recompensa.
     * @param r La recompensa recibida.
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
        health += extraHealth;
    }
    
    /**
     * @brief Representación del jugador en forma de cadena.
     * @return Cadena que representa al jugador.
     */
    public String toString() {
        String str = "";
        str += "Nombre: " + name + " , ";
        str += "ID: " + number + " , ";
        str += "Inteligencia: " + intelligence + " , ";
        str += "Fuerza: " + strength + " , ";
        str += "Salud: " + health + " , ";
        str += "Armas: " + weapons.toString() + " , ";
        str += "Escudos: " + shields.toString() + "\n";
        return str;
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
     * @param w Escudo recibido.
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
        Weapon weapon = new Weapon(Dice.weaponPower(), Dice.usesLeft());
        return weapon;
        // return new Weapon (Dice.weaponPower(), Dice.usesLeft());
    }
 
    /**
     * @brief Crea un nuevo objeto de tipo Shield con valores aleatorios.
     * @return Nuevo objeto de tipo Shield.
     */
    private Shield newShield() {
        return new Shield(Dice.shieldPower(), Dice.usesLeft());
    } 
 
    /**
     * @brief Calcula la suma de los ataques de todas las armas del personaje.
     * @return Suma de los ataques de las armas.
     */
    private float sumWeapons() {
        float sum = 0.0f;
        for (int i = 0; i < weapons.size(); i++)
            sum += weapons.get(i).attack();
        return sum;
    }

    /**
     * @brief Calcula la suma todos los escudos del personaje.
     * @return Suma de los escudos.
     */
    private float sumShields() {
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
            getWounded();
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
    private float defensiveEnergy () {
        return intelligence + sumShields(); 
    }

    /**
     * @brief Reinicia el contador de golpes consecutivos 
     * recibidos por el personaje.
     */
    private void resetHits() {
        consecutiveHITS = 0;
    }

    /**
     * @brief Reduce la salud del personaje 
     * después de recibir un golpe.
     */
    private void getWounded() {
        --health;
    }

    /**
     * @brief Incrementa el contador de golpes consecutivos r
     * ecibidos por el personaje.
     */
    private void inConquested() {
        ++consecutiveHITS;
    }
}