/** An accessory that protects the wearer from some status effects. */
public interface StatusGuard extends Accessory {

    /**
     * Tells whether this accessory blocks a status effect.
     * <p>Precondition: status != null.
     * <p>Postcondition: returns true if the status must not be applied to the
     * wearer.
     * <p>Side effects: none.
     */
    boolean blocks(String status);
}
