package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortedRegistry<K, V> {

    private final Map<K, V> registry;

    /**
     * Creates a new SortedRegistry from the given map.
     *
     * @param entries initial entries
     */
    public SortedRegistry(Map<K, V> entries) {
        this.registry = new HashMap<>(entries);
    }

    /**
     * Returns all keys in natural ascending order.
     *
     * @return sorted list of keys
     */
    public List<K> sortedKeys() {
        var getKeys = registry.keySet();

        return getKeys.stream().sorted().toList();
    }

    /**
     * Returns a new map containing only entries whose key falls
     * within the inclusive range [from, to].
     *
     * @param from lower bound (inclusive)
     * @param to   upper bound (inclusive)
     * @return map of entries in range
     */
    public Map<K, V> between(K from, K to) {
        boolean yeshy = false;
        Map<K, V> tempy = new HashMap<>();
        for (Map.Entry<K, V> entry : registry.entrySet()) {
            if (entry.getKey().equals(to) && !yeshy) {
                return Map.of();
            }

            if (entry.getKey().equals(from) && !yeshy) {
                yeshy = true;
            }

            if (yeshy) {
                tempy.put(entry.getKey(), entry.getValue());
            }

            if (entry.getKey().equals(to)) {
                break;
            }
        }
        return tempy;
    }

    public static void main(String[] args) {
        // sortedKeys
        SortedRegistry<String, Integer> r1 = new SortedRegistry<>(Map.of("c", 1, "a", 2, "b", 3));
        System.out.println(r1.sortedKeys()); // [a, b, c]

        SortedRegistry<Integer, String> r2 = new SortedRegistry<>(Map.of(3, "x", 1, "y", 2, "z"));
        System.out.println(r2.sortedKeys()); // [1, 2, 3]

        SortedRegistry<String, String> r3 = new SortedRegistry<>(new HashMap<String, String>());
        System.out.println(r3.sortedKeys()); // []

        // between
        SortedRegistry<String, Integer> r4 = new SortedRegistry<>(Map.of("a", 1, "b", 2, "c", 3, "d", 4));
        System.out.println(r4.between("b", "c")); // {b=2, c=3}

        SortedRegistry<Integer, String> r5 = new SortedRegistry<>(Map.of(1, "x", 2, "y", 3, "z"));
        System.out.println(r5.between(1, 3));  // {1=x, 2=y, 3=z}
        System.out.println(r5.between(5, 10)); // {}

        SortedRegistry<Integer, String> r6 = new SortedRegistry<>(Map.of(1, "x", 2, "y"));
        System.out.println(r6.between(2, 1)); // {}
    }
}
