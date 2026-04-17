package ee.taltech.iti0202.prototype;

import ee.taltech.iti0202.prototype.character.GameCharacter;

import java.util.HashMap;
import java.util.Map;

/**
 * Prototype Registry - a central repository of prototype objects.
 */
public class CharacterRegistry {
    Map<String, GameCharacter> prototypes = new HashMap<>();

    /**
     * Register a character prototype with a given key.
     *
     * @param key       identifier for this prototype (e.g., "basic-warrior")
     * @param prototype the character template to store
     */
    public void registerPrototype(String key, GameCharacter prototype) {
        prototypes.put(key.toLowerCase(), prototype);
    }

    /**
     * Create a new character by cloning a registered prototype.
     *
     * @param key the identifier of the prototype to clone
     * @return a copy of the prototype, or null if key not found
     */
    public GameCharacter createCharacter(String key) {
        var cloney = prototypes.get(key.toLowerCase());

        if (cloney != null) {
            return cloney.clone();
        } else {
            return null;
        }
    }

    /**
     * Check if a prototype is registered.
     *
     * @param key the identifier to check
     * @return true if prototype exists
     */
    public boolean hasPrototype(String key) {
        return prototypes.containsKey(key.toLowerCase());
    }

    /**
     * Remove a prototype from the registry.
     *
     * @param key the identifier of the prototype to remove
     * @return the removed prototype, or null if not found
     */
    public GameCharacter removePrototype(String key) {
        if (!hasPrototype(key.toLowerCase())) {
            return null;
        }

        return prototypes.remove(key.toLowerCase());
    }

    /**
     * Get all registered prototype keys.
     *
     * @return array of prototype identifiers
     */
    public String[] getRegisteredKeys() {
        return prototypes.keySet().toArray(new String[0]);
    }

    /**
     * Clear all prototypes from the registry.
     */
    public void clear() {
        prototypes.clear();
    }
}
