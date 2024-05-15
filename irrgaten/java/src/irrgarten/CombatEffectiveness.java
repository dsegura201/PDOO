
package irrgarten;

public enum CombatEffectiveness {
    FUERTE, 
    DEBIL, 
    NEUTRO;
    /* 
    public static CombatEffectiveness getEffectiveness(ELEMENT_TYPE attacker, ELEMENT_TYPE defender) {
        switch (attacker) {
            case FIRE:
                if (defender == ELEMENT_TYPE.WATER) return FUERTE;
                if (defender == ELEMENT_TYPE.EARTH) return DEBIL;
                break;
            case WATER:
                if (defender == ELEMENT_TYPE.EARTH) return FUERTE;
                if (defender == ELEMENT_TYPE.FIRE) return DEBIL;
                break;
            case AIR:
                if (defender == ELEMENT_TYPE.EARTH) return NEUTRO;
                if (defender == ELEMENT_TYPE.AIR) return DEBIL;
                break;
            case EARTH:
                if (defender == ELEMENT_TYPE.WATER) return DEBIL;
                if (defender == ELEMENT_TYPE.FIRE) return FUERTE;
                break;
        }   
        return NEUTRO;
    }
    */
}
