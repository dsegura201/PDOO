
package main;

import irrgarten.Dice;

public class Java {
    public static void main (String[] args) {
        for (int i = 0; i < 5; i++) {
            int randomPos = Dice.randomPos(1);
            System.out.println(randomPos); 
        }
        System.out.println("hoola");
    }
}