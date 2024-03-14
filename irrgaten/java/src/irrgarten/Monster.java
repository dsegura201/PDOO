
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
    } 

    public boolean dead () {
        return health <= 0;
    } 

    public float attack () {
        return Dice.intensity(strength);
    }
 
    public void setPos (int row, int col) {
        this.row = row;
        this.col = col;
    }
    
    public String toString () {
        String str = "";
        str += "Name: " + name + " , ";
        str += "intelligence: " + intelligence + " , ";
        str += "strength: " + strength + " , ";
        str += "health: " + health;
        str += "\n";
        return str;
    }

    public void gotWounded () {
        --health;
    }

    public boolean defend (float receivedAttack) {
        throw new UnsupportedOperationException();
    }
}