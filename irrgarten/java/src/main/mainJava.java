
package main;


import irrgarten.Dice;
import irrgarten.Monster;
import irrgarten.Labyrinth;

public class mainJava {
    public static void main(String[] args) {
        
        Labyrinth lab = new Labyrinth(5, 5, 2, 2);
        Monster m1 = new Monster("Monster1", Dice.randomIntelligence(), Dice.randomStrength());
        
        int[] pos = new int[2];
        pos = lab.randomEmptyPos();
        
        lab.addMonster(pos[0], pos[1], m1);
        
        System.out.println(m1.toString());
        System.out.println(lab.toString());
        
    }  
}