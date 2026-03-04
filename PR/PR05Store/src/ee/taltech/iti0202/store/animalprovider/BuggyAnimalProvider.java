package ee.taltech.iti0202.store.animalprovider;

import ee.taltech.iti0202.store.animal.Animal;

import java.util.List;
import java.util.Map;


public class BuggyAnimalProvider implements AnimalProvider {

    private final Map<Animal.Type, List<Animal>> animalDatabase;

    /**
     * Create a new buggy animal provider with a pre-provided set of animals
     *
     * @param animalDatabase Pre-provided animal database
     */
    public BuggyAnimalProvider(final Map<Animal.Type, List<Animal>> animalDatabase) {
        this.animalDatabase = animalDatabase;
    }

    @Override
    public List<Animal> provide(final Animal.Type type) {
        //TODO
        return null;
    }
}
