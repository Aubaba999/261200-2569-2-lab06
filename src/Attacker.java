/** A character that can make physical attacks. */
public interface Attacker extends Character {

    /**
     * Attacks the target physically.
     * <p>Precondition: target != null.
     * <p>Postcondition: if this character and target are both alive, target
     * receives takeDamage(power), where power depends on the attacker's
     * strength; otherwise nothing happens.
     * <p>Side effects: may reduce target's HP; prints to System.out.
     */
    void attack(Character target);
}
