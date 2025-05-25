
package irrgarten;

public class CardDeckWeapon extends CarDeck<Weapon> {
    @Override
    protected void addCards() { // hay que quitar el abstract!!! (ver ppts)!
        for (int i = 0; i < TAM; i++) {
            Weapon w = new Weapon(Dice.shieldPower(), Dice.usesLeft());
            addCard(w);
        }
    }
}