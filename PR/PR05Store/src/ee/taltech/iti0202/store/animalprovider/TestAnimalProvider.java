package ee.taltech.iti0202.store.animalprovider;

import ee.taltech.iti0202.store.animal.Animal;
import ee.taltech.iti0202.store.animal.Wombat;

import java.util.ArrayList;
import java.util.List;

public class TestAnimalProvider implements AnimalProvider {
    @Override
    public List<Animal> provide(final Animal.Type type) {
        return new ArrayList<Animal>(List.of(new Wombat("red")));
    }
}
