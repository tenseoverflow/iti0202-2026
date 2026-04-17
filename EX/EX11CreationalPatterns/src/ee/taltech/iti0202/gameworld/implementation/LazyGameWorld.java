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
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GameCharacter spawnCharacter(String prototypeKey) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean removeCharacter(String name) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getActiveCharacterCount() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<GameCharacter> getActiveCharacters() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CharacterRegistry getCharacterRegistry() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
