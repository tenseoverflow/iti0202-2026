package ee.taltech.iti0202.prototype.character;

/**
 * Mage character class.
 * Low health, high mana, magic specialist.
 */
public class Mage extends GameCharacter {
    private String spellSchool;
    private static final int MIN_MANA_AMNT = 50;
    private static final int STARTING_HEALTH = 80;
    private static final int STARTING_MANA = 200;

    /**
     * Creates a new Mage with the given name and level.
     *
     * @param name the name of the  mage
     * @param level the level of the mage
     */
    public Mage(String name, int level) {
        super(name, STARTING_HEALTH, STARTING_MANA, level);
        this.spellSchool = "Arcane";
    }

    /**
     * Copy constructor for deep copying.
     *
     * @param other the other character to copy
     */
    private Mage(Mage other) {
        super(other);
        this.spellSchool = other.spellSchool;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Mage clone() {
        return new Mage(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCharacterType() {
        return "Mage";
    }

    /**
     * Returns the mage's spell school (e.g. Arcane, Fire).
     *
     * @return the mage's spell school
     */
    public String getSpellSchool() {
        return spellSchool;
    }

    /**
     * Sets the mage's spell school.
     *
     * @param spellSchool the mage's spell school
     */
    public void setSpellSchool(String spellSchool) {
        this.spellSchool = spellSchool;
    }

    /**
     * Mage-specific ability.
     */
    public void castFireball() {
        if (getMana() >= MIN_MANA_AMNT) {
            setMana(getMana() - MIN_MANA_AMNT);
            System.out.println(getName() + " casts Fireball! Mana remaining: " + getMana());
        } else {
            System.out.println(getName() + " doesn't have enough mana!");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return super.toString() + String.format("  Spell School: %s\n", spellSchool);
    }
}
