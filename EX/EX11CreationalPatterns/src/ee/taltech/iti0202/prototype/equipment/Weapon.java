package ee.taltech.iti0202.prototype.equipment;

import ee.taltech.iti0202.prototype.Prototype;

/**
 * Represents a weapon that can be equipped by a character.
 * Demonstrates deep copying in the Prototype pattern.
 */
public class Weapon implements Prototype<Weapon> {
    private String name;
    private int damage;
    private String type;

    /**
     * Creates a new Weapon with the given properties.
     *
     * @param name the name of the weapon
     * @param damage the damage power of the weapon
     * @param type the type of the weapon
     */
    public Weapon(String name, int damage, String type) {
        this.name = name;
        this.damage = damage;
        this.type = type;
    }

    /**
     * Creates a deep copy of this weapon.
     *
     * @return a new Weapon instance with the same properties
     */
    @Override
    public Weapon clone() {
        return new Weapon(this.name, this.damage, this.type);
    }

    /**
     * Returns the weapon's name.
     *
     * @return name of the weapon
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the weapon's name.
     *
     * @param name the name of the weapon
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the weapon's damage value.
     *
     * @return damage power of the weapon
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Sets the weapon's damage value.
     *
     * @param damage the damage power of the
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }

    /**
     * Returns the weapon's type.
     *
     * @return type of the weapon
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the weapon's type.
     *
     * @param type the type of the weapon
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format("%s (%s, %d dmg)", name, type, damage);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Weapon weapon = (Weapon) o;
        return damage == weapon.damage
                && name.equals(weapon.name)
                && type.equals(weapon.type);
    }
}
