package ee.taltech.iti0202.prototype;

import ee.taltech.iti0202.prototype.character.GameCharacter;

import java.util.HashMap;
import java.util.Map;

/**
 * Prototype Registry - a central repository of prototype objects.
 */
public class CharacterRegistry {

    /**
     * Register a character prototype with a given key.
     *
     * @param key       identifier for this prototype (e.g., "basic-warrior")
     * @param prototype the character template to store
     */
    public void registerPrototype(String key, GameCharacter prototype) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Create a new character by cloning a registered prototype.
     *
     * @param key the identifier of the prototype to clone
     * @return a copy of the prototype, or null if key not found
     */
    public GameCharacter createCharacter(String key) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Check if a prototype is registered.
     *
     * @param key the identifier to check
     * @return true if prototype exists
     */
    public boolean hasPrototype(String key) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Remove a prototype from the registry.
     *
     * @param key the identifier of the prototype to remove
     * @return the removed prototype, or null if not found
     */
    public GameCharacter removePrototype(String key) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Get all registered prototype keys.
     *
     * @return array of prototype identifiers
     */
    public String[] getRegisteredKeys() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Clear all prototypes from the registry.
     */
    public void clear() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
