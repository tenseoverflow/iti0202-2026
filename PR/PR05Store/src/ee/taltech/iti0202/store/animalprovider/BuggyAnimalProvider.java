package ee.taltech.iti0202.store.animalprovider;

import ee.taltech.iti0202.store.animal.Animal;
import ee.taltech.iti0202.store.animal.Hirola;
import ee.taltech.iti0202.store.animal.Tarantula;
import ee.taltech.iti0202.store.animal.Wombat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


public class BuggyAnimalProvider implements AnimalProvider {

    private final Map<Animal.Type, List<Animal>> animalDatabase;

    private final Map<Animal.Type, Integer> animalLimit = new HashMap<>();

    /**
     * Create a new buggy animal provider with a pre-provided set of animals
     *
     * @param animalDatabase Pre-provided animal database
     */
    public BuggyAnimalProvider(final Map<Animal.Type, List<Animal>> animalDatabase) {
        this.animalDatabase = animalDatabase;

        for (Map.Entry<Animal.Type, List<Animal>> entry : animalDatabase.entrySet()) {
            animalLimit.put(entry.getKey(), 0);
        }
    }

    @Override
    public List<Animal> provide(final Animal.Type type) {
        if (!animalDatabase.containsKey(type)) {
            return new LinkedList<>();
        }

        if (animalLimit.get(type) > 2) {
            return new LinkedList<>();
        }

        List<Animal> randomAnimals = new LinkedList<>(
                List.of(new Wombat("red"), new Hirola("blue"), new Tarantula("red"), new Hirola("red"),
                        new Wombat("black")));

        List<Animal> tempList = new ArrayList<>();

        for (int i = 0; i < Math.random() * 5; i++) {
            tempList.add(randomAnimals.get((int) (Math.random() * randomAnimals.size())));
        }

        for (Map.Entry<Animal.Type, List<Animal>> entry : animalDatabase.entrySet()) {
            if (entry.getKey().equals(type)) {
                animalLimit.put(type, animalLimit.get(type) + 1);
                tempList.addAll(entry.getValue());
            }
        }

        return tempList;
    }
}
