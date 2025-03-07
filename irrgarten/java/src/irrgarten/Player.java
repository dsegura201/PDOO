 

package irrgarten;

import java.util.ArrayList;

public class Player {
    
    private static final int MAX_WEAPONS = 2;
    private static final int MAX_SHIELDS = 3;
    private static final int INITIAL_HEALTH = 10;
    private static final int HITS2LOSE = 3;
    private static final int INVALID_POS = -1;
    
    private String name;
    private char number;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    private int consecutiveHits;
    
    private ArrayList<Shield> shields;
    private ArrayList<Weapon> weapons;
    
    public Player(char number, float intelligence, float strength) {
        this.number = number;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
        this.name = "Player #" + number;
        this.row = INVALID_POS;
        this.col = INVALID_POS;
        this.consecutiveHits = 0;
        this.shields = new ArrayList<>();
        this.weapons = new ArrayList<>();
        // para fijo:
        //Shield[] shields = new Shield[10];
    }
    
    public void resurrect() {
        /*
        add(E element) → Agrega un elemento al final.
        add(int index, E element) → Inserta un elemento en una posición específica.
        get(int index) → Obtiene el elemento en la posición dada.
        set(int index, E element) → Modifica un elemento en una posición específica.
        remove(int index) → Elimina un elemento en una posición dada.
        remove(Object o) → Elimina la primera ocurrencia de un elemento específico.
        size() → Retorna el número de elementos en la lista.
        contains(Object o) → Verifica si un elemento está en la lista.
        clear() → Elimina todos los elementos de la lista.
        isEmpty() → Verifica si la lista está vacía.
        */
        shields.clear();
        weapons.clear();
        health = INITIAL_HEALTH;
        resetHits();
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
    
    // metodo move
    
    public float attack() {
        return strength + sumWeapons();
    }
    
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }
    
    // metodo receiveReward
    // metodo receiveWeapon
    // metodo receiveShield
    
    private boolean manageHit(float receivedAttack) {
        return false;
    }
    
    private Weapon newWeapon() {
        Weapon w = new Weapon(Dice.weaponPower(), Dice.usesLeft());
        return w;
    }
    
    private Shield newShield() {
        Shield s = new Shield(Dice.shieldPower(), Dice.usesLeft());
        return s;
    }
    
    private float defensiveEnergy() {
        return intelligence + sumShields();
    }
    
    private void resetHits() {
        consecutiveHits = 0;
    }
    
    private void gotWounded() {
        health--;
    }
    
    private void incConsecutiveHits() {
        consecutiveHits++;
    }
    
    private float sumWeapons() {
        float sum = 0.0f;
        for (int i = 0; i < weapons.size(); i++)
            sum += weapons.get(i).attack();
        return sum;
    }
    
    private float sumShields() {
        float sum = 0.0f;
        for (int i = 0; i < shields.size(); i++)
            sum += shields.get(i).protect();
        return sum;
    }
    
    public String toString() {
        return "Nombre: " + name +
               "Inteligencia: " + intelligence +
               "Fuerza: " + strength + 
               "Salud: " + health +
               "Fila: " + row + 
               "Columna: " + col + "\n";
    }
}