
package irrgarten;

import java.util.Random;

public class Dice {
    
    private static final int MAX_USES = 5;
    private static final float MAX_INTELLIGENCE = 10.0f;
    private static final float MAX_STRENGTH = 10.0f;
    private static final float RESURRECT_PROB = 0.3f;
    private static final int WEAPONS_REWARD = 2;
    private static final int SHIELDS_REWARD = 3;
    private static final int HEALTH_REWARD = 5;
    private static final int MAX_ATTACK = 3;
    private static final int MAX_SHIELD = 2;

    private static Random generator = new Random();

    // Devuelve un numero entre [0, max), sin incluir max
    public static int randomPos (int max) {
        return generator.nextInt(max);
    }

    public static int whoStarts (int nplayers) {
        return generator.nextInt(nplayers);
    }

    // generator.nextFloat() devuelve un nuenumeromro entre [0,1) * 10.0
    // creo q asi esta bien, sino mirar la sol :)
    public static float randomIntelligence () {
        return generator.nextFloat() * MAX_INTELLIGENCE;
    }

    public static float randomStrength () {
        return generator.nextFloat() * MAX_STRENGTH;    
    }

    // posible implementacion:
    public static boolean resurrectPlayer() {
        return generator.nextFloat() < RESURRECT_PROB;
    }

    // posible implementacion
    // next devuelve un valor entre [0, WEAPONS_REWARD-1], por eso pongo + 1
    public static int weaponsReward() {
        return generator.nextInt(WEAPONS_REWARD + 1);        
    }

    // posible implementacion
    public static int shieldsReward() {
        return generator.nextInt(SHIELDS_REWARD + 1);
    }

    // posible implementacion
    public static int healthReward() {
        return generator.nextInt(HEALTH_REWARD + 1);
    }
    
    public static float weaponPower() {
        return generator.nextFloat() * MAX_ATTACK;
    }
    

    public static float shieldPower() {
        return generator.nextFloat() * MAX_SHIELD;    
    }

    public static int usesLeft() {
        return generator.nextInt(MAX_USES + 1);
    }    

    public static float intensity(float competence) {
        return generator.nextFloat() * competence;
    }    

    // !!!!!!!!!!!!!!!!!!!!!!! //
    public static boolean discardElement(int usesLeft) {
        if (usesLeft == MAX_USES) 
            return false;
        if (usesLeft == 0) 
            return true;
        int restantes = Dice.usesLeft();
        float probabilidad = 1.0f / restantes;
        if (probabilidad < 1)
            return false;
        return true; 
    }    
}