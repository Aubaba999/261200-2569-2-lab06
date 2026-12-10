/** A ribbon that blocks every status effect. Anyone can equip it. */
public class Ribbon implements StatusGuard {

    /**
     * Precondition: none.
     * <p>Postcondition: returns "Ribbon".
     * <p>Side effects: none.
     */
    public String getName() { return "Ribbon"; }

    /**
     * Precondition: none.
     * <p>Postcondition: always returns true.
     * <p>Side effects: none.
     */
    public boolean canBeEquippedBy(Character c) { return true; }

    /**
     * Precondition: none.
     * <p>Postcondition: always returns true (every status is blocked).
     * <p>Side effects: none.
     */
    public boolean blocks(String status) { return true; }
}
