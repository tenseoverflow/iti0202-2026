package ee.taltech.iti0202.exam;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * A generic class that finds the best value for every category.
 *
 * @param <K> category type
 * @param <V> value type, must be comparable
 */
public class BestPerCategory<K, V> {

    private final List<K> categories;
    private final List<V> values;

    /**
     * Creates a new BestPerCategory from category and value lists.
     *
     * @param categories list of categories
     * @param values list of values
     */
    public BestPerCategory(List<K> categories, List<V> values) {
        this.categories = List.copyOf(categories);
        this.values = List.copyOf(values);
    }

    /**
     * Returns a map where every category is mapped to its highest value.
     * Order follows the first occurrence of each category.
     * Returns empty map if lists have different lengths or are both empty.
     *
     * @return map from category to best value
     */
    public Map<K, V> bestValues() {
        Map<K, V> temp = new HashMap<>();

        for (var category : categories) {
            for (var value : values) {
                temp.put(category, value);
            }
        }



        return temp;
    }

    /**
     * Returns all categories whose best value is at least the given limit.
     * Order follows the first occurrence of each category.
     *
     * @param limit minimum accepted best value, inclusive
     * @return list of qualifying categories
     */
    public List<K> categoriesAtLeast(V limit) {
        Map<K, V> tempy = bestValues();

        return null;
    }

    /**
     * Returns the top n categories ranked by their best value (descending).
     * If n is larger than the number of categories, returns all of them.
     * If n is 0 or negative, returns an empty list.
     *
     * @param n how many top categories to return
     * @return list of top category keys
     */
    public List<K> getTopCategories(int n) {
        return null;
    }

    public static void main(String[] args) {
        BestPerCategory<String, Integer> points = new BestPerCategory<>(
                List.of("math", "java", "math", "java", "english"),
                List.of(60, 75, 90, 70, 88)
        );
        System.out.println(points.bestValues());          // {math=90, java=75, english=88}
        System.out.println(points.categoriesAtLeast(80)); // [math, english]
        System.out.println(points.getTopCategories(2));   // [math, english]

        BestPerCategory<String, String> words = new BestPerCategory<>(
                List.of("a", "a", "b", "b"),
                List.of("cat", "dog", "apple", "banana")
        );
        System.out.println(words.bestValues());           // {a=dog, b=banana}
        System.out.println(words.categoriesAtLeast("car")); // [a]
    }
}
