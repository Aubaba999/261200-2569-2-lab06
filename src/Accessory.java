/** An item that a character can equip. */
public interface Accessory {

    /**
     * Returns the display name of the accessory.
     * <p>Precondition: none.
     * <p>Postcondition: returns a non-null, non-empty name.
     * <p>Side effects: none.
     */
    String getName();

    /**
     * Tells whether a character is allowed to equip this accessory.
     * <p>Precondition: c != null.
     * <p>Postcondition: returns true if c meets this accessory's requirement.
     * Does not check the 3-slot limit or duplicates (equip() does that).
     * <p>Side effects: none.
     */
    boolean canBeEquippedBy(Character c);
}
