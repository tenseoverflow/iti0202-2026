package ee.taltech.iti0202.prototype.character;

import ee.taltech.iti0202.prototype.Prototype;
import ee.taltech.iti0202.prototype.equipment.Armor;
import ee.taltech.iti0202.prototype.equipment.Weapon;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for game characters.
 * Demonstrates the Prototype pattern with deep copying of equipment.
 * <p>
 * This implementation shows why we need custom Prototype instead of Cloneable:
 * - We need deep copy of equipment (weapon, armor, inventory)
 * - We want type-safe copying (returns GameCharacter, not Object)
 * - We avoid clone()'s checked exceptions and shallow copy issues
 */
public abstract class GameCharacter implements Prototype<GameCharacter> {
    private String name;
    private int health;
    private int mana;
    private int level;
    private Weapon weapon;
    private Armor armor;
    private final List<String> inventory;

    /**
     * Creates a new game character with the given stats.
     *
     * @param name   the name of the character
     * @param health the health of the character
     * @param mana   the mana of the character
     * @param level  the level of the character
     */
    protected GameCharacter(String name, int health, int mana, int level) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.level = level;
        this.inventory = new ArrayList<>();
    }

    /**
     * Copy constructor for deep copying.
     * Protected so subclasses can use it.
     *
     * @param other the character to copy
     */
    protected GameCharacter(GameCharacter other) {
        List<String> inventoryCopy = new ArrayList<>(other.inventory);

        this.name = other.name;
        this.health = other.health;
        this.mana = other.mana;
        this.level = other.level;
        this.weapon = other.weapon != null ? other.weapon.clone() : null;
        this.armor = other.armor;
        this.inventory = inventoryCopy;
    }

    /**
     * Subclasses must implement this to return their specific type.
     * This demonstrates the Prototype pattern.
     *
     * @return tag should be present and have description.
     */
    @Override
    public abstract GameCharacter clone();

    /**
     * Get character type (Warrior, Mage, etc.)
     * Used for identification and registry lookups.
     *
     * @return the character type
     */
    public abstract String getCharacterType();

    // Equipment management

    /**
     * Equips a weapon to this character.
     *
     * @param weapon the weapon to equip
     */
    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Equips armor to this character.
     *
     * @param armor the armor of this character
     */
    public void equipArmor(Armor armor) {
        this.armor = armor;
    }

    /**
     * Adds an item to this character's inventory.
     *
     * @param item the item going to be added
     */
    public void addToInventory(String item) {
        this.inventory.add(item);
    }

    // Getters and setters

    /**
     * Returns the character's name.
     *
     * @return the name of the character
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the character's name.
     *
     * @param name the name of the character
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the character's current health points.
     *
     * @return the health of the character
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the character's health points.
     *
     * @param health the health of the character
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Returns the character's current mana points.
     *
     * @return the mana of the character
     */
    public int getMana() {
        return mana;
    }

    /**
     * Sets the character's mana points.
     *
     * @param mana the mana of the character
     */
    public void setMana(int mana) {
        this.mana = mana;
    }

    /**
     * Returns the character's level.
     *
     * @return the level of the character
     */
    public int getLevel() {
        return level;
    }

    /**
     * Sets the character's level.
     *
     * @param level the level of the character
     */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Returns the equipped weapon, or null if none.
     *
     * @return the equipped weapon, otherwise null
     */
    public Weapon getWeapon() {
        return weapon;
    }

    /**
     * Returns the equipped armor, or null if none.
     *
     * @return armor
     */
    public Armor getArmor() {
        return armor;
    }

    /**
     * Returns a copy of the character's inventory list.
     *
     * @return a copy of the inventory list
     */
    public List<String> getInventory() {
        return new ArrayList<>(inventory);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s (Level %d %s)\n", name, level, getCharacterType()));
        sb.append(String.format("  HP: %d, Mana: %d\n", health, mana));
        if (weapon != null) {
            sb.append(String.format("  Weapon: %s\n", weapon));
        }
        if (armor != null) {
            sb.append(String.format("  Armor: %s\n", armor));
        }
        if (!inventory.isEmpty()) {
            sb.append(String.format("  Inventory: %s\n", inventory));
        }
        return sb.toString();
    }
}
