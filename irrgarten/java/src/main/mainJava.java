
package main;

import irrgarten.Shield;
import irrgarten.Weapon;

public class mainJava {
    public static void main(String[] args) {
        
        
        Weapon w = new Weapon(0.3f, 1);
        Shield s = new Shield(0.5f, 1);
        
        
        System.out.println(w.toString());
        System.out.println(s.toString());
        
    }
    
}
