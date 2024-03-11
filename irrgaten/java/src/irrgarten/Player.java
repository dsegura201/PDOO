
package irrgarten;

import java.util.ArrayList;

public class Player {
   
    private static final int MAX_WEAPONS = 2;
    private static final int MAX_SHIELDS = 3;
    private static final int INITIAL_HEALTH = 10;
    private static final int HITS2LOSE = 3;
    private String name;
    private char number;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    private int consecutiveHITS = 0;

    // no lo pone en el esquema, sin embargo en el PDF pone:
    // inicializar listas de escudos y armas?:
    ////////////////////////////////////////////////////////////////////
    private ArrayList<Shield> shields;
    private ArrayList<Weapon> weapons;
    ////////////////////////////////////////////////////////////////////
 
    public Player(char number, float intelligence, float strength) {
        this.number = number;
        this.intelligence = intelligence;
        this.strength = strength;
        this.name = "Player #" + number;
        //this.health = INITIAL_HEALTH;
    }

    ////////////////////////////////////////////////////////////////////
    public void resurrect() {
        this.health = INITIAL_HEALTH;
        shields = new ArrayList<>();
        weapons = new ArrayList<>();
        consecutiveHITS = 0;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public char getNumber() {
        return number;
    }

    public void setPos(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public boolean dead() {
        return health <= 0;
    }

    public Directions move(Directions direction, Directions[] validMoves) {
        throw new UnsupportedOperationException();
    }

    public float attack() {
        return strength + sumWeapons();
    }
    
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }
    
    public void receiveReward(String r) {
        throw new UnsupportedOperationException();
    }
    
    ////////////////////////////////////////////////////////////////////
    public String toString() {
        return "";
    }
     
    private void receiveWeapon(Weapon w) {
        throw new UnsupportedOperationException();
    }
    
    private void receiveShields(Shield s) {
        throw new UnsupportedOperationException();      
    }

    private Weapon newWeapon() {
        Weapon weapon = new Weapon (Dice.weaponPower(), Dice.usesLeft());
        return weapon;
        // return new Weapon (Dice.weaponPower(), Dice.usesLeft());
    }

    private Shield newShield() {
        return new Shield (Dice.shieldPower(), Dice.usesLeft());
    } 

    ////////////////////////////////////////////////////////////////////
    private float sumWeapons() {
        float sum = 0.0f;
        for (int i = 0; i < weapons.size(); i++)
            sum += weapons.get(i).attack();
        return sum;
    }

    ////////////////////////////////////////////////////////////////////
    private float sumShields() {
        float sum = 0.0f;
        for (int i = 0; i < shields.size(); i++)
            sum += shields.get(i).protect();
        return sum;
    }

    private boolean manageHit(float receivedAttack) {
        throw new UnsupportedOperationException(); 
    }

    private void resetHits() {
        consecutiveHITS = 0;
    }

    private void getWounded() {
        --health;
    }

    private void inConquested() {
        ++consecutiveHITS;
    }
}