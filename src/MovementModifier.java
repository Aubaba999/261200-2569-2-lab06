/** An accessory that changes how fast the wearer moves and how often it dodges. */
public interface MovementModifier extends Accessory {

    /**
     * Returns the factor applied to the wearer's speed.
     * <p>Precondition: none.
     * <p>Postcondition: returns a value &gt; 0 (1.0 means no change).
     * <p>Side effects: none.
     */
    double getSpeedMultiplier();

    /**
     * Returns the extra chance to dodge an attack.
     * <p>Precondition: none.
     * <p>Postcondition: returns a probability with 0.0 &lt;= result &lt;= 1.0.
     * <p>Side effects: none.
     */
    double getDodgeChance();
}
