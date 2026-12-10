/** A strong melee character: 120 HP, 0 MP, high strength. */
public class Fighter extends BaseCharacter implements Attacker {
    private int weaponPower = 2;

    /**
     * Creates a Fighter.
     * <p>Precondition: name != null.
     * <p>Postcondition: a living Fighter with base stats
     * Stats(120, 0, 14, 2, 8, 10), HP 120, MP 0 and no accessories.
     * <p>Side effects: none.
     */
    public Fighter(String name) {
        super(name, new Stats(120, 0, 14, 2, 8, 10));
    }

    /**
     * Hits the target with power getStats().strength() * 2.
     * <p>Precondition: target != null.
     * <p>Postcondition: if this Fighter and target are both alive, calls
     * target.takeDamage(strength * 2); otherwise nothing happens.
     * <p>Side effects: may reduce target's HP; prints to System.out.
     */
    public void attack(Character target) {
        hit(target, getStats().strength() * weaponPower);
    }
}
