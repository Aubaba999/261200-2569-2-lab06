/** A character that can cast spells using magic points (MP). */
public interface SpellCaster extends Character {

    /**
     * Returns the current magic points.
     * <p>Precondition: none.
     * <p>Postcondition: returns an int with 0 &lt;= result &lt;= starting MP.
     * <p>Side effects: none.
     */
    int getMp();

    /**
     * Casts a spell on a target.
     * <p>Precondition: spell != null, target != null.
     * <p>Postcondition: if the spell is known, MP is enough and both characters
     * are alive, MP is reduced by the spell's cost and the spell's effect is
     * applied; otherwise MP and target are unchanged.
     * <p>Side effects: may change this character's MP and target's HP;
     * prints to System.out.
     */
    void castSpell(String spell, Character target);
}
