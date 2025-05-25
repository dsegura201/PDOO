/**
 * @file Monster.java
 * 
 * @brief Clase que representa un monstruo dentro del juego.
 */

package irrgarten;

/**
 * @class Monster
 * @brief Representa un enemigo del juego con atributos de combate y posición.
 */
public class Monster extends LabyrinthCharacter { 

    private static final int INITIAL_HEALTH = 5; /**< Salud inicial del monstruo */

    /**
     * @brief Constructor de Monster.
     * 
     * @param name         Nombre del monstruo.
     * @param intelligence Nivel de inteligencia.
     * @param strength     Nivel de fuerza.
     */
    public Monster(String name, float intelligence, float strength) {
        super(name, intelligence, strength, INITIAL_HEALTH);
    }

    /**
     * @brief Calcula el valor de ataque del monstruo.
     * 
     * @return Valor de ataque basado en la fuerza.
     */
    @Override
    public float attack() {
        return Dice.intensity(getStrength());
    }

    /**
     * @brief Defiende al monstruo de un ataque recibido.
     * 
     * @param receivedAttack Valor del ataque recibido.
     * @return Verdadero si el monstruo muere como resultado del ataque.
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