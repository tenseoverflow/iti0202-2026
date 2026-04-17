package ee.taltech.iti0202.prototype.equipment;

import ee.taltech.iti0202.prototype.Prototype;

/**
 * Represents armor that can be equipped by a character.
 * Demonstrates deep copying in the Prototype pattern.
 */
public class Armor implements Prototype<Armor> {
    private String name;
    private int defense;
    private String material;

    /**
     * Creates a new Armor with the given properties.
     *
     * @param name the name of the armor
     * @param defense the defense power of the armor
     * @param material the material of the armor
     */
    public Armor(String name, int defense, String material) {
        this.name = name;
        this.defense = defense;
        this.material = material;
    }

    /**
     * Creates a deep copy of this armor.
     *
     * @return a new Armor instance with the same properties
     */
    @Override
    public Armor clone() {
        return new Armor(this.name, this.defense, this.material);
    }

    /**
     * Returns the armor's name.
     *
     * @return the name of the armor
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the armor's name.
     *
     * @param name the name of the armor
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the armor's defense value.
     *
     * @return the defence value of the armor
     */
    public int getDefense() {
        return defense;
    }

    /**
     * Sets the armor's defense value.
     *
     * @param defense the defense value of the armor
     */
    public void setDefense(int defense) {
        this.defense = defense;
    }

    /**
     * Returns the armor's material.
     *
     * @return the material of the armor
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Sets the armor's material.
     *
     * @param material the material of the armor
     */
    public void setMaterial(String material) {
        this.material = material;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format("%s (%s, %d def)", name, material, defense);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Armor armor = (Armor) o;
        return defense == armor.defense
                && name.equals(armor.name)
                && material.equals(armor.material);
    }
}
