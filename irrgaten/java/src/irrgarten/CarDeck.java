
package irrgarten;

import java.util.ArrayList;
import java.util.Collections;

public abstract class CarDeck <T> {

    private ArrayList<T> carDeck;

    public CarDeck() {
        // mirarlo en los apuntes
        carDeck = new ArrayList<>(); // ver en las transp. no se pone el T otra vez?
    }

    protected abstract void addCards();

    protected void addCard (T card) {
        carDeck.add(card);
    }

    public T nextCard() {
        if (carDeck.isEmpty()) {
            addCards(); // cualquier hijo tiene que tener addcards, y se llamara a ese
            Collections.shuffle(carDeck);
        }
        T card = carDeck.get(0);
        carDeck.remove(0);
        return card;
    }
}