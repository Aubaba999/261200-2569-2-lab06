/** A magic user: 70 HP, 40 MP, high magic. */
public class Mage extends BaseCharacter implements SpellCaster {

    /**
     * Creates a Mage.
     * <p>Precondition: name != null.
     * <p>Postcondition: a living Mage with base stats
     * Stats(70, 40, 4, 15, 3, 9), HP 70, MP 40 and no accessories.
     * <p>Side effects: none.
     */
    public Mage(String name) {
        super(name, new Stats(70, 40, 4, 15, 3, 9));
    }

    /**
     * Casts "Fire" (5 MP) or "Thunder" (8 MP) on the target.
     * <p>Precondition: spell != null, target != null.
     * <p>Postcondition: same as BaseCharacter.cast(spell, target).
     * <p>Side effects: may reduce this Mage's MP and target's HP;
     * prints to System.out.
     */
    public void castSpell(String spell, Character target) {
        cast(spell, target);
    }
}
