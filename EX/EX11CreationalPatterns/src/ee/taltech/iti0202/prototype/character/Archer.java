package ee.taltech.iti0202.prototype.character;

/**
 * Archer character class.
 * Medium health and mana, ranged combat specialist.
 */
public class Archer extends GameCharacter {
    private int arrows;
    private static final int STARTING_ARROWS = 50;
    private static final int STARTING_MANA = 80;
    private static final int STARTING_HEALTH = 100;

    /**
     * Creates a new Archer with the given name and level.
     *
     * @param name the name of the archer
     * @param level the level of the archer
     */
    public Archer(String name, int level) {
        super(name, STARTING_HEALTH, STARTING_MANA, level);
        this.arrows = STARTING_ARROWS;
    }

    /**
     * Copy constructor for deep copying.
     *
     * @param other the other character to copy
     */
    private Archer(Archer other) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Archer clone() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCharacterType() {
        return "Archer";
    }

    /**
     * Returns the number of arrows remaining.
     *
     * @return the arrows remaining
     */
    public int getArrows() {
        return arrows;
    }

    /**
     * Sets the number of arrows.
     *
     * @param arrows the amount of arrows
     */
    public void setArrows(int arrows) {
        this.arrows = arrows;
    }

    /**
     * Archer-specific ability.
     */
    public void shootArrow() {
        if (arrows > 0) {
            arrows--;
            System.out.println(getName() + " shoots an arrow! Arrows remaining: " + arrows);
        } else {
            System.out.println(getName() + " is out of arrows!");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return super.toString() + String.format("  Arrows: %d\n", arrows);
    }
}
