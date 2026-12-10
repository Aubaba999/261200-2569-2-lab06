/**
 * An immutable set of character stats.
 * hp and mp are the starting (maximum) hit points and magic points.
 */
public record Stats(int hp, int mp, int strength, int magic, int defense, int speed) {

    /**
     * Adds two sets of stats together.
     * <p>Precondition: o != null.
     * <p>Postcondition: returns a new Stats whose every field is the sum of the
     * matching fields of this and o.
     * <p>Side effects: none (this and o are not changed).
     */
    public Stats plus(Stats o) {
        return new Stats(hp + o.hp, mp + o.mp, strength + o.strength,
                magic + o.magic, defense + o.defense, speed + o.speed);
    }
}
