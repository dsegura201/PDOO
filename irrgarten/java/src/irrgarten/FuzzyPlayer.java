
package irrgarten;

import java.util.ArrayList;

public class FuzzyPlayer extends Player {

    public FuzzyPlayer(Player other) {
        super(other);
    }

    @Override
    public Directions move(Directions direction, ArrayList<Directions> validMoves) {
        Directions preference = super.move(direction, validMoves);
        return Dice.nextStep(preference, validMoves, getIntelligence());
    }

    @Override
    public float attack() {
        return sumWeapons() + Dice.intensity(getStrength());
    }

    // q es esto?
    protected float defensiveEnergy() {
        return sumShields() + Dice.intensity(getIntelligence());
    }

    @Override 
    public String toString() {
        return "Fuzzy: " + super.toString();
    }
}