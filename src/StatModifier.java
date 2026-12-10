/** An accessory that adds a fixed bonus to the wearer's stats. */
public interface StatModifier extends Accessory {

    /**
     * Returns the stat bonus of this accessory.
     * <p>Precondition: none.
     * <p>Postcondition: returns a non-null Stats that is added to the wearer's
     * base stats; the same value is returned on every call.
     * <p>Side effects: none.
     */
    Stats getBonus();
}
