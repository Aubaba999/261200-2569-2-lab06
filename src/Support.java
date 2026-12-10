/** A balanced character that can both attack and cast spells, and buff itself. */
public class Support extends BaseCharacter implements Attacker, SpellCaster {
    private boolean buffed = false;

    /**
     * Creates a Support.
     * <p>Precondition: name != null.
     * <p>Postcondition: a living, unbuffed Support with base stats
     * Stats(90, 25, 9, 9, 5, 11), HP 90, MP 25 and no accessories.
     * <p>Side effects: none.
     */
    public Support(String name) {
        super(name, new Stats(90, 25, 9, 9, 5, 11));
    }

    /**
     * Hits the target with power getStats().strength() * 2.
     * <p>Precondition: target != null.
     * <p>Postcondition: if this Support and target are both alive, calls
     * target.takeDamage(strength * 2); otherwise nothing happens.
     * <p>Side effects: may reduce target's HP; prints to System.out.
     */
    public void attack(Character target) {
        hit(target, getStats().strength() * 2);
    }

    /**
     * Casts "Buff" on itself, or "Fire"/"Thunder" on the target.
     * <p>Precondition: spell != null; target != null unless spell is "Buff".
     * <p>Postcondition: if spell is "Buff", behaves like buffSelf() and target
     * is ignored; otherwise same as BaseCharacter.cast(spell, target).
     * <p>Side effects: may change MP, the buffed flag and target's HP;
     * prints to System.out.
     */
    public void castSpell(String spell, Character target) {
        if (spell.equals("Buff")) buffSelf();
        else cast(spell, target);
    }

    /**
     * Returns total stats, adding +6 strength and +6 magic while buffed.
     * <p>Precondition: none.
     * <p>Postcondition: returns super.getStats(), plus Stats(0, 0, 6, 6, 0, 0)
     * if buffed is true.
     * <p>Side effects: none.
     */
    @Override
    public Stats getStats() {
        Stats s = super.getStats();
        return buffed ? s.plus(new Stats(0, 0, 6, 6, 0, 0)) : s;
    }

    /**
     * Buffs this Support once for the rest of the battle.
     * <p>Precondition: none.
     * <p>Postcondition: if not already buffed and MP &gt;= 6, MP is reduced by 6
     * and buffed becomes true; otherwise nothing changes.
     * <p>Side effects: may change MP and buffed; prints to System.out on success.
     */
    private void buffSelf() {
        if (buffed || mp < 6) return;
        mp -= 6;
        buffed = true;
        System.out.println(getName() + " buffs itself (MP " + mp + ")");
    }
}
