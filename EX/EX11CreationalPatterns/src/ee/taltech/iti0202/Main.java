package ee.taltech.iti0202;

import ee.taltech.iti0202.gameworld.GameWorld;
import ee.taltech.iti0202.gameworld.GameWorldClient;
import ee.taltech.iti0202.gameworld.implementation.EnumGameWorld;
import ee.taltech.iti0202.gameworld.implementation.LazyGameWorld;
import ee.taltech.iti0202.prototype.CharacterRegistry;
import ee.taltech.iti0202.prototype.character.Archer;
import ee.taltech.iti0202.prototype.character.GameCharacter;
import ee.taltech.iti0202.prototype.character.Mage;
import ee.taltech.iti0202.prototype.character.Warrior;
import ee.taltech.iti0202.prototype.equipment.Armor;
import ee.taltech.iti0202.prototype.equipment.Weapon;

public class Main {

    public static void main(String[] args) {

        final int LEVEL_THREE = 3;
        final int LEVEL_FIVE = 5;
        final int LEVEL_FIFTY = 50;
        final int LEVEL_EIGHTY = 80;
        final int RAGE = 25;
        final int DAMAGE = 999;
        final int TEN = 10;
        final int EIGHT = 8;

        // --- Prototype: deep clone ---

        Warrior original = new Warrior("Conan", LEVEL_FIVE);
        original.equipWeapon(new Weapon("Greatsword", LEVEL_FIFTY, "Two-handed"));
        original.equipArmor(new Armor("Plate Mail", LEVEL_EIGHTY, "Steel"));
        original.addToInventory("Health Potion");
        original.setRage(RAGE);

        Warrior clone = original.clone();

        System.out.println(original == clone);        // false
        System.out.println(clone.getName());           // Conan
        System.out.println(clone.getRage());           // 25

        // Modify clone — original must stay unchanged
        clone.setName("Clone Conan");
        clone.getWeapon().setDamage(DAMAGE);

        System.out.println(original.getName());                // Conan
        System.out.println(original.getWeapon().getDamage());  // 50

        // Covariant return types — no cast needed
        Mage mageClone = new Mage("Gandalf", TEN).clone();
        Archer archerClone = new Archer("Legolas", EIGHT).clone();
        System.out.println(mageClone.getCharacterType());    // Mage
        System.out.println(archerClone.getCharacterType());  // Archer

        // --- CharacterRegistry ---

        CharacterRegistry registry = new CharacterRegistry();
        registry.registerPrototype("guard", new Warrior("Guard", LEVEL_THREE));

        GameCharacter g1 = registry.createCharacter("guard");
        GameCharacter g2 = registry.createCharacter("guard");
        g1.setName("Alpha");
        g2.setName("Beta");

        System.out.println(g1.getName());  // Alpha
        System.out.println(g2.getName());  // Beta
        System.out.println(registry.createCharacter("guard").getName());  // Guard (template unchanged)
        System.out.println(registry.createCharacter("missing"));  // null

        // --- Singleton: LazyGameWorld ---

        LazyGameWorld world = LazyGameWorld.getInstance();
        System.out.println(world == LazyGameWorld.getInstance());  // true

        world.spawnCharacter("warrior");
        world.spawnCharacter("mage");
        System.out.println(world.getActiveCharacterCount());  // 2

        world.removeCharacter("Warrior");
        System.out.println(world.getActiveCharacterCount());  // 1

        // --- Singleton: EnumGameWorld ---

        EnumGameWorld enumWorld = EnumGameWorld.INSTANCE;
        System.out.println(enumWorld == EnumGameWorld.INSTANCE);  // true

        for (int i = 0; i < GameWorld.MAX_CHARACTERS; i++) {
            enumWorld.spawnCharacter("archer");
        }
        System.out.println(enumWorld.getActiveCharacterCount());     // 5
        System.out.println(enumWorld.spawnCharacter("warrior"));     // null (world full)

        // --- GameWorldClient: Logger ---

        GameWorldClient.spawnAndLog("mage");     // INFO: SPAWNED Mage 'Mage' into the world
        GameWorldClient.removeAndLog("Ghost");   // WARNING: Character 'Ghost' not found in the world.
    }
}
