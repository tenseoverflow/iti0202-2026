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
 * Lazy initialization singleton implementation of {@link GameWorld}.
 *
 * <p>The instance is created on the first call to {@link #getInstance()}.
 */
public final class LazyGameWorld implements GameWorld {

    private static LazyGameWorld instance;

    private final CharacterRegistry registry;
    private final List<GameCharacter> activeCharacters;

    private LazyGameWorld() {
        this.registry = new CharacterRegistry();
        this.activeCharacters = new ArrayList<>();

        registry.registerPrototype("warrior", new Warrior("Warrior", 1));
        registry.registerPrototype("mage", new Mage("Mage", 1));
        registry.registerPrototype("archer", new Archer("Archer", 1));
    }

    /**
     * Returns the singleton instance, creating it on first call.
     *
     * @return the LazyGameWorld instance
     */
    public static LazyGameWorld getInstance() {
        if (instance == null) {
            instance = new LazyGameWorld();
        }
        return instance;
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
