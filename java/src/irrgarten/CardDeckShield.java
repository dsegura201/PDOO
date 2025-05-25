
package irrgarten;

public class CardDeckShield extends CarDeck<Shield> {
    @Override
    protected void addCards() { // hay que quitar el abstract!!! (ver ppts)!
        for (int i = 0; i < TAM; i++) {
            Shield s = new Shield(Dice.shieldPower(), Dice.usesLeft());
            addCard(s);
        }
    }
}