
/**
 * @file Dice.java
 * 
 * @brief Clase que simula un dado para generar valores aleatorios.
 */

package irrgarten;

import java.util.ArrayList;
import java.util.Random;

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
        // devuelve el valor entre [0, max[
        return generator.nextInt(max); 
    }
    
    /**
     * Método para determinar qué jugador comienza la partida.
     * 
     * @param nPlayers Número de jugadores en la partida.
     * @return El índice del jugador que comienza.
     */
    public static int whoStarts(int nPlayers) {
        return generator.nextInt(nPlayers);  
    }
    
    /**
     * Método para generar un valor aleatorio de inteligencia.
     * 
     * @return Valor aleatorio de inteligencia.
     */
    public static float randomIntelligence() {
        // devuelve el valor entre [0, MAX_INTELLIGENCE[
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
     * falso en caso contrario.
     */
    public static boolean resurrectPlayer() {
        // true en el 30% de los casos
        return generator.nextFloat() < RESURRECT_PROB;  
    }
    
    /**
     * Método para determinar la cantidad de armas que
     * recibe el jugador como recompensa.
     * 
     * @return La cantidad de armas recibidas.
     */
    public static int weaponsReward() {
        // devuelve el valor entre [0, WEAPONS_REWARD]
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
     * falso en caso contrario.
     */
    public static boolean discardElement(int usesLeft) {
        float prob = (float) usesLeft / MAX_USES;
        return generator.nextFloat() >= prob;
        // SI usesLeft == 0, siempre devuelve true
        // SI usesLeft == MAX_USES, siempre devuelve false
    } 

    /**
     * Método para determinar la siguiente dirección que tomará un jugador.
     * 
     * Si la inteligencia aleatoria generada supera la inteligencia del jugador, se elige 
     * una dirección aleatoria de entre las válidas. En caso contrario, se sigue la 
     * dirección de preferencia proporcionada.
     * 
     * @param preference Dirección preferida por el jugador.
     * @param validMoves Lista de movimientos válidos disponibles.
     * @param intelligence Valor de inteligencia del jugador.
     * @return La dirección seleccionada para el siguiente paso.
     */
    public static Directions nextStep(Directions preference, ArrayList<Directions> validMoves, float intelligence){
        Directions result = preference;
        if(Dice.randomIntelligence() > intelligence){
            int random = generator.nextInt(validMoves.size());
            result = validMoves.get(random);          
        }
        return result;    
    }
}