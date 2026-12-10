import java.util.List;

/**
 * A character in the battle game. A character has a name, hit points (HP),
 * stats, a list of status effects and at most 3 equipped accessories.
 */
public interface Character {

    /**
     * Returns the character's name.
     * <p>Precondition: none.
     * <p>Postcondition: returns the name given when the character was created.
     * <p>Side effects: none.
     */
    String getName();

    /**
     * Returns the current hit points.
     * <p>Precondition: none.
     * <p>Postcondition: returns an int with 0 &lt;= result &lt;= starting HP.
     * <p>Side effects: none.
     */
    int getHp();

    /**
     * Tells whether the character can still act.
     * <p>Precondition: none.
     * <p>Postcondition: returns true if and only if getHp() &gt; 0.
     * <p>Side effects: none.
     */
    boolean isAlive();

    /**
     * Receives an attack of the given raw power.
     * <p>Precondition: amount &gt;= 0.
     * <p>Postcondition: either the attack is dodged and HP is unchanged, or HP is
     * reduced by max(1, amount - defense), never going below 0.
     * <p>Side effects: may change HP; uses the shared random generator;
     * prints the result to System.out.
     */
    void takeDamage(int amount);

    /**
     * Returns the character's total stats including accessory bonuses.
     * <p>Precondition: none.
     * <p>Postcondition: returns base stats plus the bonus of every equipped
     * StatModifier (plus any class-specific bonus, e.g. a Support's buff).
     * <p>Side effects: none.
     */
    Stats getStats();

    /**
     * Returns the movement speed.
     * <p>Precondition: none.
     * <p>Postcondition: returns getStats().speed() multiplied by the speed
     * multiplier of every equipped MovementModifier.
     * <p>Side effects: none.
     */
    double getMoveSpeed();

    /**
     * Tries to give the character a status effect such as "POISON".
     * <p>Precondition: status != null.
     * <p>Postcondition: returns false (and adds nothing) if an equipped
     * StatusGuard blocks the status; otherwise adds status to the list of
     * statuses and returns true.
     * <p>Side effects: may modify the list of statuses; prints to System.out.
     */
    boolean applyStatus(String status);

    /**
     * Tries to equip an accessory.
     * <p>Precondition: a != null.
     * <p>Postcondition: returns true and adds a to the accessories if fewer than
     * 3 accessories are equipped, a is not already equipped and
     * a.canBeEquippedBy(this) is true; otherwise returns false and the
     * accessories are unchanged.
     * <p>Side effects: may modify the list of accessories; prints to System.out.
     */
    boolean equip(Accessory a);

    /**
     * Removes an accessory.
     * <p>Precondition: none (a may be null or not equipped).
     * <p>Postcondition: returns true and removes a if it was equipped;
     * otherwise returns false and nothing changes.
     * <p>Side effects: may modify the list of accessories.
     */
    boolean unequip(Accessory a);

    /**
     * Returns the equipped accessories.
     * <p>Precondition: none.
     * <p>Postcondition: returns an unmodifiable copy of the accessories, in the
     * order they were equipped; size is between 0 and 3.
     * <p>Side effects: none (changing the character later does not change the
     * returned list).
     */
    List<Accessory> getAccessories();
}
