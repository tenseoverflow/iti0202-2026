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

    // ...

}
