package ee.taltech.iti0202.gameworld;

import ee.taltech.iti0202.gameworld.implementation.LazyGameWorld;
import ee.taltech.iti0202.prototype.character.GameCharacter;

import java.util.logging.Logger;

/**
 * Client class demonstrating singleton usage with Java's built-in {@link Logger}.
 */
public class GameWorldClient {

    // Declare logger and singleton implementation of your choice here

    /**
     * Spawns a character and logs the result.
     *
     * <p>Logs INFO on success, WARNING if the world is full.</p>
     *
     * @param prototypeKey the prototype key to spawn
     */
    public static void spawnAndLog(String prototypeKey) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Removes a character by name and logs the result.
     *
     * <p>Logs INFO on success, WARNING if the character was not found.</p>
     *
     * @param name the character name to remove
     */
    public static void removeAndLog(String name) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
