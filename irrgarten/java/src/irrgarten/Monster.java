
package irrgarten;

public class Monster {
     
    private static final int INITIAL_HEALTH = 5;
    private String name;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    
    public Monster(String name, float intelligence, float strength) {
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
        this.row = -1;
        this.col = -1;
    }
    
    public boolean dead() {
        return health <= 0;
    }
    
    public float attack() {
        return Dice.intensity(strength);
    }
    
    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }
    
    private void gotWounded() {
        health--;
    }
    
    public boolean defend(float receivedAttack) {
        boolean isDead = dead();
        if (!isDead) {
            float defensiveEnergy = Dice.intensity(intelligence);
            if (defensiveEnergy < receivedAttack) {
                gotWounded();
                isDead = dead();
            }
        }
        return isDead;
    }
    
    public String toString() {
        return "Nombre: " + name +
               " Inteligencia: " + intelligence +
               " Fuerza: " + strength + 
               " Salud: " + health +
               " Fila: " + row + 
               " Columna: " + col + "\n";
    }
}