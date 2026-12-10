/** Boots that make the wearer 1.5x faster and add 30% dodge chance. Anyone can equip them. */
public class WingedBoots implements MovementModifier {
    private final double speedMultiplier = 1.5;
    private final double dodgeChance = 0.3;

    /**
     * Precondition: none.
     * <p>Postcondition: returns "Winged Boots".
     * <p>Side effects: none.
     */
    public String getName() { return "Winged Boots"; }

    /**
     * Precondition: none.
     * <p>Postcondition: always returns true.
     * <p>Side effects: none.
     */
    public boolean canBeEquippedBy(Character c) { return true; }

    /**
     * Precondition: none.
     * <p>Postcondition: returns 1.5.
     * <p>Side effects: none.
     */
    public double getSpeedMultiplier() { return speedMultiplier; }

    /**
     * Precondition: none.
     * <p>Postcondition: returns 0.3.
     * <p>Side effects: none.
     */
    public double getDodgeChance() { return dodgeChance; }
}
