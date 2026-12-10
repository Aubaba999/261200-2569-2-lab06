/** A gauntlet that gives +20 HP and +10 strength. Only for Attackers. */
public class PowerGauntlet implements StatModifier {
    private final Stats bonus = new Stats(20, 0, 10, 0, 0, 0);

    /**
     * Precondition: none.
     * <p>Postcondition: returns "Power Gauntlet".
     * <p>Side effects: none.
     */
    public String getName() { return "Power Gauntlet"; }

    /**
     * Precondition: c != null.
     * <p>Postcondition: returns true if and only if c is an Attacker.
     * <p>Side effects: none.
     */
    public boolean canBeEquippedBy(Character c) { return c instanceof Attacker; }

    /**
     * Precondition: none.
     * <p>Postcondition: returns Stats(20, 0, 10, 0, 0, 0).
     * <p>Side effects: none.
     */
    public Stats getBonus() { return bonus; }
}
