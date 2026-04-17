package ee.taltech.iti0202.gameworld;

import ee.taltech.iti0202.prototype.CharacterRegistry;
import ee.taltech.iti0202.prototype.character.GameCharacter;

import java.util.List;

/**
 * Interface for a game world that manages active characters.
 *
 * <p>The game world acts as a central manager for character instances.
 * Characters are spawned by cloning prototypes from a {@link CharacterRegistry},
 * demonstrating how the Singleton and Prototype patterns work together.</p>
 */
public interface GameWorld {

    /** Maximum number of characters that can be active in the world simultaneously. */
    int MAX_CHARACTERS = 5;

    /**
     * Spawns a new character by cloning the prototype registered under the given key.
     *
     * @param prototypeKey the registry key for the prototype to clone
     * @return the spawned character, or {@code null} if the world is full
     */
    GameCharacter spawnCharacter(String prototypeKey);

    /**
     * Removes a character from the world by name.
     *
     * @param name the name of the character to remove
     * @return {@code true} if the character was found and removed, {@code false} otherwise
     */
    boolean removeCharacter(String name);

    /**
     * Returns the number of currently active characters.
     *
     * @return the active character count
     */
    int getActiveCharacterCount();

    /**
     * Returns a defensive copy of the active characters list.
     *
     * @return list of active characters
     */
    List<GameCharacter> getActiveCharacters();

    /**
     * Returns the character registry used by this game world.
     *
     * @return the character registry
     */
    CharacterRegistry getCharacterRegistry();
}
