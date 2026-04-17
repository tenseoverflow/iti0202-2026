package ee.taltech.iti0202.gameworld;

import ee.taltech.iti0202.gameworld.implementation.LazyGameWorld;
import ee.taltech.iti0202.prototype.character.GameCharacter;

import java.util.logging.Logger;

/**
 * Client class demonstrating singleton usage with Java's built-in {@link Logger}.
 */
public class GameWorldClient {

    // Declare logger and singleton implementation of your choice here
    static Logger logger = Logger.getLogger(GameWorldClient.class.getName()); // päris tark init, geeksforgeeks credit

    /**
     * Spawns a character and logs the result.
     *
     * <p>Logs INFO on success, WARNING if the world is full.</p>
     *
     * @param prototypeKey the prototype key to spawn
     */
    public static void spawnAndLog(String prototypeKey) {
        GameCharacter spawny = LazyGameWorld.getInstance().spawnCharacter(prototypeKey);

        if (spawny == null) {
            logger.warning("FAILED to spawn character. World is full.");
        } else {
            String getTheName = spawny.getName().substring(0, 1).toUpperCase() + spawny.getName().substring(1);

            logger.info(String.format("SPAWNED %s '%s' into the world", spawny.getCharacterType(), getTheName));
        }
    }

    /**
     * Removes a character by name and logs the result.
     *
     * <p>Logs INFO on success, WARNING if the character was not found.</p>
     *
     * @param name the character name to remove
     */
    public static void removeAndLog(String name) {
        var removed = LazyGameWorld.getInstance().removeCharacter(name);
        if (removed) {
            logger.info(String.format("REMOVED '%s' from the world", name));
        } else {
            logger.warning(String.format("Character '%s' not found in the world.", name));
        }
    }
}
