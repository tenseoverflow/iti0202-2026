package ee.taltech.iti0202.prototype.character;

/**
 * Warrior character class.
 * High health, low mana, melee combat specialist.
 */
public class Warrior extends GameCharacter {
    private int rage;
    private static final int STARTING_MANA = 30;
    private static final int RAGE_ON_BESERK = 50;
    private static final int STARTING_HEALTH = 150;

    /**
     * Creates a new Warrior with the given name and level.
     *
     * @param name the name of the warrior
     * @param level the level of the warrior
     */
    public Warrior(String name, int level) {
        super(name, STARTING_HEALTH, STARTING_MANA, level);
        this.rage = 0;
    }

    /**
     * Copy constructor for deep copying.
     *
     * @param other character to copy
     */
    private Warrior(Warrior other) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Warrior clone() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCharacterType() {
        return "Warrior";
    }

    /**
     * Returns the warrior's current rage level.
     *
     * @return rage the rage of the warrior
     */
    public int getRage() {
        return rage;
    }

    /**
     * Sets the warrior's rage level.
     *
     * @param rage the warrior's rage level
     */
    public void setRage(int rage) {
        this.rage = rage;
    }

    /**
     * Warrior-specific ability.
     */
    public void berserk() {
        this.rage += RAGE_ON_BESERK;
        System.out.println(getName() + " enters berserk mode! Rage: " + rage);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return super.toString() + String.format("  Rage: %d\n", rage);
    }
}
