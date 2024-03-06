
package main;

import irrgarten.Dice;
import irrgarten.Directions;
import irrgarten.GameCharacter;
import irrgarten.GameState;
import irrgarten.Orientation;
import irrgarten.Shield;
import irrgarten.Weapon;

public class Java {
    public static void main (String[] args) {
        for (int i = 0; i < 5; i++) {
            int randomPos = Dice.randomPos(1);
            System.out.println(randomPos);
        }
        System.out.println(Dice.discardElement(3));
        System.out.println("pepe");
    }
}