
package main;

import irrgarten.Directions;
import irrgarten.Game;
import irrgarten.Labyrinth;
import irrgarten.Monster;
import irrgarten.Orientation;
import irrgarten.Player;

public class Java {
    public static void main (String[] args) {
        

        Labyrinth labyrinth = new Labyrinth(5, 5, 3, 1);
        String str = labyrinth.toString();
       
        System.out.println(str);
        
    }
}