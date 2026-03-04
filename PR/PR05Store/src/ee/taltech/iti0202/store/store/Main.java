package ee.taltech.iti0202.store.store;

import ee.taltech.iti0202.store.animal.Animal;
import ee.taltech.iti0202.store.animalprovider.TestAnimalProvider;

public class Main {
    public static void main(final String[] args) {
        final AnimalStore store = new AnimalStore(new TestAnimalProvider());
        System.out.println(store.getAnimals(Animal.Type.WOMBAT, "red", 10));
    }
}
