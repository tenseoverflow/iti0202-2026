package ee.taltech.iti0202.gameworld.implementation;

import ee.taltech.iti0202.gameworld.GameWorld;
import ee.taltech.iti0202.prototype.CharacterRegistry;
import ee.taltech.iti0202.prototype.character.Archer;
import ee.taltech.iti0202.prototype.character.GameCharacter;
import ee.taltech.iti0202.prototype.character.Mage;
import ee.taltech.iti0202.prototype.character.Warrior;

import java.util.ArrayList;
import java.util.List;

/**
 * Enum-based singleton implementation of {@link GameWorld}.
 *
 * <p>Using an enum guarantees thread safety, serialization safety,
 * and protection against reflection attacks. The trade-off is that
 * enums cannot extend classes, so the game world logic must be
 * implemented directly rather than inherited.</p>
 *
 * <p>This approach is recommended by Joshua Bloch in "Effective Java" (Item 3).</p>
 */
public enum EnumGameWorld implements GameWorld {

    INSTANCE;

    private final CharacterRegistry registry;
    private final List<GameCharacter> activeCharacters;

    EnumGameWorld() {
        this.registry = new CharacterRegistry();
        this.activeCharacters = new ArrayList<>();

        registry.registerPrototype("warrior", new Warrior("Warrior", 1));
        registry.registerPrototype("mage", new Mage("Mage", 1));
        registry.registerPrototype("archer", new Archer("Archer", 1));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GameCharacter spawnCharacter(String prototypeKey) {
        if (getActiveCharacterCount() >= MAX_CHARACTERS) {
            return null;
        }

        GameCharacter clonedPrototype = registry.createCharacter(prototypeKey);

        if (clonedPrototype == null) {
            return null;
        }

        activeCharacters.add(clonedPrototype);

        return clonedPrototype;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean removeCharacter(String name) {
        return activeCharacters.removeIf(gameCharacter -> gameCharacter.getName().equals(name));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getActiveCharacterCount() {
        return activeCharacters.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<GameCharacter> getActiveCharacters() {
        if (activeCharacters == null || activeCharacters.isEmpty()) {
            return List.of();
        }

        return new ArrayList<>(activeCharacters);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CharacterRegistry getCharacterRegistry() {
        return registry;
    }
}
