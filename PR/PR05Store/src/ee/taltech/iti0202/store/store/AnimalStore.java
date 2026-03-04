package ee.taltech.iti0202.store.store;

import ee.taltech.iti0202.store.animal.Animal;
import ee.taltech.iti0202.store.animalprovider.AnimalProvider;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AnimalStore {

    AnimalProvider animalProvider;

    /**
     * Create a new AnimalStore with a provider
     *
     * @param animalProvider provider from where to take items
     */
    public AnimalStore(final AnimalProvider animalProvider) {
        this.animalProvider = animalProvider;
    }

    /**
     * Gets a list of up to {count} animals with the given {type} and {colour}.
     * This method should use animal provider which is set in constructor.
     * As the provider only can filter by type, you have to filter by colour yourself.
     * Also, the number of results from provider is not defined, you have to call the provider
     * multiple times to get all the results (but not more than required).
     * The results should come in the order provided by the provider.
     * Also, provider can return duplicate animals. You should return only unique animals.
     * If the provider returns an empty list, stop calling it
     * and return whatever you have by that point.
     *
     * @param animalType Type.
     * @param color      Colour used when filtering.
     * @param count      Maximum number of result to return.
     * @return Maximum {count} number of animals with the given type and colour.
     */
    public List<Animal> getAnimals(final Animal.Type animalType, final String color, final int count) {
        Set<Animal> providedAnimals = new LinkedHashSet<>();
        boolean notProvided = true;
        while (notProvided) {
            List<Animal> getProvide = animalProvider.provide(animalType);

            if (getProvide.isEmpty()) {
                break;
            }

            for (Animal animal : getProvide) {
                if (animal.getColor().equals(color)) {
                    providedAnimals.add(animal);
                }
                if (providedAnimals.size() >= count) {
                    notProvided = false;
                    break;
                }
            }
        }

        return new ArrayList<>(providedAnimals);
    }
}
