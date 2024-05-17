/**
 * @file Monster.java
 * @brief Contiene la definición de la clase Monster.
 */

package irrgarten;

/**
 * @brief Clase que representa un monstruo en el juego.
 */
public class Monster extends LabyrinthCharacter {
    private static final int INITIAL_HEALTH = 5; /// < Salud inicial del monstruo. 
      
    /**
     * @brief Constructor de la clase Monster.
     * @param name Nombre del monstruo.
     * @param intelligence Inteligencia del monstruo.
     * @param strength Fuerza del monstruo.
     */
    public Monster(String name, float intelligence, float strength) {
        super(name, intelligence, strength, INITIAL_HEALTH);
    } 
    
    /**
     * @brief Realiza un ataque.
     * @return La intensidad del ataque.
     */
    @Override
    public float attack() {
        return Dice.intensity(getStrength());
    }
    
    /**
     * @brief El monstruo se defiende de un ataque recibido.
     * @param receivedAttack El ataque recibido.
     * @return true si el monstruo se defiende con éxito, 
     * false en caso contrario.
     */
    @Override
    public boolean defend(float receivedAttack) {
        boolean isDead = dead();
        if (!isDead) {
            float defensiveEnergy = Dice.intensity(getIntelligence());
            if (defensiveEnergy < receivedAttack) {
                gotWounded();
                isDead = dead();
            }
        }
        return isDead;
    }
}
