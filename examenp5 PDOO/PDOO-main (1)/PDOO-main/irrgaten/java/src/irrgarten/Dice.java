/**
 * @file Dice.java
 * @brief Clase que simula un dado para generar valores aleatorios en el juego Irrgarten.
 *
 * Este archivo contiene la clase Dice que proporciona métodos para generar valores aleatorios
 * utilizados en el juego, como la inteligencia, la fuerza, las recompensas, etc.
 */

 package irrgarten;

 import java.util.ArrayList;
 import java.util.Random;

/**
 * Clase que simula un dado para generar valores aleatorios en el juego.
 */
public class Dice {
    private static final int MAX_USES = 5; /**< Número máximo de usos */
    private static final float MAX_INTELLIGENCE = 10.0f; /**< Valor máximo de inteligencia */
    private static final float MAX_STRENGTH = 10.0f; /**< Valor máximo de fuerza */
    private static final float RESURRECT_PROB = 0.3f; /**< Probabilidad de resurrección */
    private static final int WEAPONS_REWARD = 2; /**< Recompensa máxima de armas */
    private static final int SHIELDS_REWARD = 3; /**< Recompensa máxima de escudos */
    private static final int HEALTH_REWARD = 5; /**< Recompensa máxima de salud */
    private static final int MAX_ATTACK = 3; /**< Máxima potencia de ataque */
    private static final int MAX_SHIELD = 2; /**< Máxima potencia de escudo */
    private static Random generator = new Random(); /**< Generador de números aleatorios */

    /**
     * Método para generar un número aleatorio entre 0 y max (exclusivo).
     * 
     * @param max Valor máximo (exclusivo) del número aleatorio.
     * @return El número aleatorio generado.
     */
    public static int randomPos(int max) {
        return generator.nextInt(max);
    }
    
    public static int randomTeleport (int tam) {
        return generator.nextInt(tam);
    }

    /**
     * Método para determinar qué jugador comienza la partida.
     * 
     * @param nplayers Número de jugadores en la partida.
     * @return El índice del jugador que comienza.
     */
    public static int whoStarts(int nplayers) {
        return generator.nextInt(nplayers);
    }

    /**
     * Método para generar un valor aleatorio de inteligencia.
     * 
     * @return Valor aleatorio de inteligencia.
     */
    public static float randomIntelligence() {
        return generator.nextFloat() * MAX_INTELLIGENCE;
    }

    /**
     * Método para generar un valor aleatorio de fuerza.
     * 
     * @return Valor aleatorio de fuerza.
     */
    public static float randomStrength() {
        return generator.nextFloat() * MAX_STRENGTH;
    }

    /**
     * Método para determinar si un jugador debe ser resucitado.
     * 
     * @return Verdadero si el jugador debe ser resucitado,
     *         falso en caso contrario.
     */
    public static boolean resurrectPlayer() {
        return generator.nextFloat() < RESURRECT_PROB;
    }

    /**
     * Método para determinar la cantidad de armas que
     * recibe el jugador como recompensa.
     * 
     * @return La cantidad de armas recibidas.
     */
    public static int weaponsReward() {
        return generator.nextInt(WEAPONS_REWARD + 1);
    }

    /**
     * Método para determinar la cantidad de escudos que
     * recibe el jugador como recompensa.
     * 
     * @return La cantidad de escudos recibidos.
     */
    public static int shieldsReward() {
        return generator.nextInt(SHIELDS_REWARD + 1);
    }

    /**
     * Método para determinar la cantidad de salud que recibe
     * el jugador como recompensa.
     * 
     * @return La cantidad de salud recibida.
     */
    public static int healthReward() {
        return generator.nextInt(HEALTH_REWARD + 1);
    }

    /**
     * Método para generar un valor aleatorio de la potencia de un arma.
     * 
     * @return Valor aleatorio de la potencia del arma.
     */
    public static float weaponPower() {
        return generator.nextFloat() * MAX_ATTACK;
    }

    /**
     * Método para generar un valor aleatorio de la potencia de un escudo.
     * 
     * @return Valor aleatorio de la potencia del escudo.
     */
    public static float shieldPower() {
        return generator.nextFloat() * MAX_SHIELD;
    }

    /**
     * Método para determinar el número de usos restantes de un arma o escudo.
     * 
     * @return El número de usos restantes.
     */
    public static int usesLeft() {
        return generator.nextInt(MAX_USES + 1);
    }

    /**
     * Método que devuelve la cantidad de competencia aplicada.
     * 
     * @param competence Número de competencia.
     * @return valor aleatorio entre [0, competence[
     */
    public static float intensity(float competence) {
        return generator.nextFloat() * competence;
    }

    /**
     * Método para determinar si un arma o escudo debe ser descartado.
     * 
     * @param usesLeft Número de usos restantes del arma o escudo.
     * @return Verdadero si el arma o escudo debe ser descartado,
     *         falso en caso contrario.
     */
    public static boolean discardElement(int usesLeft) {
        if (usesLeft == MAX_USES)
            return false;
        else if (usesLeft == 0)
            return true;
        else {
            float probability = 1.0f / usesLeft;
            return generator.nextFloat() < probability;
        }
    }

    /**
     * Este método devolverá la dirección de movimiento preferente (primer parámetro) 
     * con una probabilidad proporcional al valor de inteligencia suministrado 
     * (tercer parámetro). 
     * En el caso de no generar como resultado la dirección indicada por el 
     * primer parámetro, se elegirá una al azar de las válidas 
     * (contenidas en el segundo parámetro).
     * 
     * @param preference La dirección preferida.
     * @param validMoves Lista de direcciones válidas.
     * @param intelligence Nivel de inteligencia del jugador.
     * @return La dirección seleccionada.
     */
    public static Directions nextStep(Directions preference, ArrayList<Directions> validMoves, float intelligence) {
        if (generator.nextFloat() * MAX_INTELLIGENCE < intelligence)
            return preference;
        else {
            int mov = generator.nextInt(validMoves.size());
            return validMoves.get(mov);
        }
    }
} 
