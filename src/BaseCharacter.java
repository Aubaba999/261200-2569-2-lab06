import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public abstract class BaseCharacter implements Character {
    private static final Random RANDOM = new Random(2026);
    private final String name;
    private final List<Accessory> accessories = new ArrayList<>();
    private final List<String> statuses = new ArrayList<>();
    protected final Stats baseStats;
    protected int hp;
    protected int mp;

    /**
     * Creates a character with full HP and MP.
     * <p>Precondition: name != null, baseStats != null, baseStats.hp() &gt; 0,
     * baseStats.mp() &gt;= 0.
     * <p>Postcondition: hp == baseStats.hp(), mp == baseStats.mp(), no
     * accessories and no statuses.
     * <p>Side effects: none.
     */
    public BaseCharacter(String name, Stats baseStats) {
        this.name = name;
        this.baseStats = baseStats;
        this.hp = baseStats.hp();
        this.mp = baseStats.mp();
    }

    /** Precondition: none. Postcondition: returns name. Side effects: none. */
    public String getName() { return name; }

    /** Precondition: none. Postcondition: returns hp (0 &lt;= hp). Side effects: none. */
    public int getHp() { return hp; }

    /** Precondition: none. Postcondition: returns mp (0 &lt;= mp). Side effects: none. */
    public int getMp() { return mp; }

    /** Precondition: none. Postcondition: returns hp &gt; 0. Side effects: none. */
    public boolean isAlive() { return hp > 0; }

    /**
     * Precondition: none.
     * <p>Postcondition: returns an unmodifiable copy of the accessories.
     * <p>Side effects: none.
     */
    public List<Accessory> getAccessories() { return List.copyOf(accessories); }

    /**
     * Precondition: none.
     * <p>Postcondition: returns baseStats plus getBonus() of every equipped
     * StatModifier.
     * <p>Side effects: none.
     */
    public Stats getStats() {
        Stats total = baseStats;
        for (Accessory a : accessories) {
            if (a instanceof StatModifier m) total = total.plus(m.getBonus());
        }
        return total;
    }

    /**
     * Precondition: none.
     * <p>Postcondition: returns getStats().speed() times the product of
     * getSpeedMultiplier() of every equipped MovementModifier.
     * <p>Side effects: none.
     */
    public double getMoveSpeed() {
        double speed = getStats().speed();
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier m) speed *= m.getSpeedMultiplier();
        }
        return speed;
    }

    /**
     * Receives an attack.
     * <p>Precondition: amount &gt;= 0.
     * <p>Postcondition: with probability
     * dodge = speed / 100 + sum of getDodgeChance() of MovementModifiers,
     * hp is unchanged (dodged). Otherwise
     * hp = max(0, old hp - max(1, amount - defense)).
     * <p>Side effects: may change hp; advances the shared RANDOM generator
     * (this affects every other character); prints to System.out.
     */
    public void takeDamage(int amount) {
        double dodge = getStats().speed() / 100.0;
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier m) dodge += m.getDodgeChance();
        }
        if (RANDOM.nextDouble() < dodge) {
            System.out.println("  " + name + " dodged!");
            return;
        }
        hp = Math.max(0, hp - Math.max(1, amount - getStats().defense()));
        System.out.println("  " + name + " HP " + hp + (isAlive() ? "" : " (defeated)"));
    }

    /**
     * Precondition: status != null.
     * <p>Postcondition: if any equipped StatusGuard blocks status, returns false
     * and statuses is unchanged; otherwise status is appended to statuses
     * (duplicates allowed) and returns true.
     * <p>Side effects: may modify statuses; prints to System.out.
     */
    public boolean applyStatus(String status) {
        for (Accessory a : accessories) {
            if (a instanceof StatusGuard g && g.blocks(status)) {
                System.out.println("  " + a.getName() + " blocks " + status);
                return false;
            }
        }
        statuses.add(status);
        System.out.println("  " + name + " is " + status);
        return true;
    }

    /**
     * Precondition: a != null.
     * <p>Postcondition: returns true and appends a to accessories if
     * accessories.size() &lt; 3, a is not already equipped by this character and
     * a.canBeEquippedBy(this); otherwise returns false and nothing changes.
     * <p>Note: the same accessory object may be equipped by other characters.
     * <p>Side effects: may modify accessories (and so getStats(),
     * getMoveSpeed(), dodge chance and status protection); prints to System.out.
     */
    public boolean equip(Accessory a) {
        boolean ok = accessories.size() < 3 && !accessories.contains(a) && a.canBeEquippedBy(this);
        if (ok) accessories.add(a);
        System.out.println(name + (ok ? " equips " : " cannot equip ") + a.getName());
        return ok;
    }

    /**
     * Precondition: none.
     * <p>Postcondition: returns true and removes a if it was equipped; otherwise
     * returns false. hp is not changed even if a gave an HP bonus.
     * <p>Side effects: may modify accessories. Prints nothing.
     */
    public boolean unequip(Accessory a) {
        return accessories.remove(a);
    }

    /**
     * Shared physical attack used by Fighter and Support.
     * <p>Precondition: target != null, damage &gt;= 0.
     * <p>Postcondition: if this and target are both alive, calls
     * target.takeDamage(damage); otherwise does nothing.
     * <p>Side effects: may reduce target's HP; prints to System.out.
     */
    protected void hit(Character target, int damage) {
        if (!isAlive() || !target.isAlive()) return;
        System.out.println(name + " attacks " + target.getName());
        target.takeDamage(damage);
    }

    /**
     * Shared spell casting used by Mage and Support.
     * Known spells: "Fire" costs 5 MP, "Thunder" costs 8 MP.
     * <p>Precondition: spell != null, target != null.
     * <p>Postcondition: if spell is known, mp &gt;= cost and this and target are
     * both alive, then mp is reduced by cost and target receives
     * takeDamage(magic * cost / 2). Otherwise mp and target are unchanged.
     * <p>Side effects: may change mp and target's HP; prints to System.out.
     */
    protected void cast(String spell, Character target) {
        int cost = spell.equals("Fire") ? 5 : spell.equals("Thunder") ? 8 : -1;
        if (cost < 0 || mp < cost || !isAlive() || !target.isAlive()) {
            System.out.println(name + " cannot cast " + spell);
            return;
        }
        mp -= cost;
        System.out.println(name + " casts " + spell + " on " + target.getName() + " (MP " + mp + ")");
        target.takeDamage(getStats().magic() * cost / 2);
    }

    /**
     * Precondition: none.
     * <p>Postcondition: returns a one-line summary of name, HP, MP, stats,
     * move speed and statuses.
     * <p>Side effects: none.
     */
    @Override
    public String toString() {
        return name + " HP " + hp + ", MP " + mp + ", " + getStats() + ", move " + getMoveSpeed()
                + (statuses.isEmpty() ? "" : ", " + statuses);
    }
}
