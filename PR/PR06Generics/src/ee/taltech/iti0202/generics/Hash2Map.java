package ee.taltech.iti0202.generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Hash2Map<RootKey, K, V> {

    private final Map<RootKey, Map<K, V>> map;

    /**
     * Constructor
     */
    public Hash2Map() {
        map = new HashMap<>();
    }

    /**
     * Count the number of values of a specific type across all inner maps.
     * <p>
     * Hint: Class<?> has a method called isAssignableFrom, which checks if
     * said class is of certain type (or is a child of it)
     *
     * @param h2m   the Hash2Map to search
     * @param clazz the Class object representing the type to count
     * @return number of values in all inner maps that are instances of the given class
     */
    public static int countValuesOfType(Hash2Map<?, ?, ?> h2m, Class<?> clazz) {
        int counter = 0;
        for (var inner : h2m.getAllValues()) {
            if (inner == null) {
                continue;
            }
            if (clazz.isAssignableFrom(inner.getClass())) {
                counter++;
            }
        }
        return counter;
    }

    /**
     * Add key-value pair to inner map
     * Create inner map if necessary
     *
     * @param key root map key
     * @param k   inner map key
     * @param v   inner map value
     */
    void put(RootKey key, K k, V v) {

        if (this.map.containsKey(key)) {
            this.map.get(key).put(k, v);
        } else {
            var innerMap = new HashMap<K, V>();
            innerMap.put(k, v);

            this.map.put(key, innerMap);
        }
    }

    /**
     * Return all root map keys
     *
     * @return all root map keys
     */
    Set<RootKey> getKeys() {
        return map.keySet();
    }

    /**
     * Return all inner map keys by rootKey
     *
     * @param rootKey rootKey to search
     * @return set of inner map keys
     */
    Set<K> getKeys(RootKey rootKey) {
        return map.getOrDefault(rootKey, new HashMap<>()).keySet();
    }

    /**
     * Get value depending on root key and inner key
     *
     * @param rootKey root key
     * @param k       inner key
     * @return value
     */
    V get(RootKey rootKey, K k) {
        if (!map.containsKey(rootKey) || !map.get(rootKey).containsKey(k)) {
            return null;
        }

        return map.get(rootKey).get(k);
    }

    /**
     * Return the inner map associated with the given root key.
     * If the root key does not exist, returns an empty map.
     *
     * @param rootKey root key to look up
     * @return inner map of key-value pairs for the given root key, or an empty map if not found
     */
    Map<K, V> getMap(RootKey rootKey) {
        return map.getOrDefault(rootKey, new HashMap<>());
    }

    /**
     * Get all inner map values, keep duplicates
     *
     * @return list
     */
    List<V> getAllValues() {
        var allValues = new ArrayList<V>();
        for (var entry : map.entrySet()) { // Map.Entry<RootKey, Map<K, V>> asendus, aga tõenäoliselt kehv stiil
            //            for (V value : entry.getValue().values()) {
            //                allValues.add(value);
            //            }
            allValues.addAll(entry.getValue().values());
        }
        return allValues;
    }

    /**
     * Count all entries across all root keys and their inner maps.
     *
     * @param h2m the Hash2Map to count entries from
     * @return total number of key-value pairs in all inner maps
     */
    public static int countAllEntries(Hash2Map<?, ?, ?> h2m) {
        int counter = 0;
        //        for (var outer : h2m.getKeys()) {
        //            counter++;
        //        }

        for (var inner : h2m.getAllValues()) {
            counter++;
        }

        return counter;
    }

    /**
     * Merge one or more other Hash2Maps into this map.
     * Combines all entries from the provided maps into this map.
     * If a root key exists in multiple maps, the inner maps are merged.
     * If a value exists in both inner maps, then overwrite it with the new value.
     *
     * @param others one or more Hash2Map instances to merge into this map
     */
    @SafeVarargs
    public final void merge(Hash2Map<? extends RootKey, ? extends K, ? extends V>... others) {
        for (var other : others) {  // var infers Hash2Map<? extends RootKey, ? extends K, ? extends V>
            for (var entry : other.map.entrySet()) {
                var localRootKey = entry.getKey();
                if (map.containsKey(localRootKey)) {
                    for (var inner : entry.getValue().entrySet()) {
                        map.get(localRootKey).put(inner.getKey(), inner.getValue());
                    }
                } else {
                    for (var inner : entry.getValue().entrySet()) {
                        this.put(localRootKey, inner.getKey(), inner.getValue());
                    }
                }
            }
        }
    }

    static void main(String[] args) {
        var map1 = new Hash2Map<String, String, Integer>();
        map1.put("Estonia", "Paul", 12);
        map1.put("Estonia", "Mari", 17);
        map1.put("Finland", "Matti", 16);

        var map2 = new Hash2Map<String, String, Integer>();
        map2.put("Finland", "Itti", 13);
        map2.put("Latvia", "Reins", 10);

        var map3 = new Hash2Map<String, String, Integer>();
        map3.put("Latvia", "Kaira", 17);
        map3.put("Estonia", "Jaan", 14);

        map1.merge(map2, map3);

        System.out.println(map1.getKeys()); // [Latvia, Finland, Estonia]
        System.out.println(map1.getKeys("Estonia")); // [Paul, Mari, Jaan]
        System.out.println(map1.get("Finland", "Matti")); // 16
        System.out.println(map1.get("Finland", "Reins")); // null
        System.out.println(map1.getKeys("Sweden")); // []
        System.out.println(map1.getMap("Estonia")); // {Paul=12, Mari=17, Jaan=14}
        System.out.println(map1.getMap("Sweden")); // {}
        System.out.println(map1.getAllValues()); // [12, 17, 14, 16, 13, 10, 17]

        System.out.println(Hash2Map.countAllEntries(map1)); // 7
        System.out.println(Hash2Map.countValuesOfType(map1, Integer.class)); // 7
        System.out.println(Hash2Map.countValuesOfType(map1, String.class)); // 0


        // Kontrolli ka, et kõik järgnevad koodiribad EI kompileeruks:
        //        map1.put(1, 2, "sdf");
        //        List<String> allValues = map1.getAllValues();
        //        Set<Map> keys = map1.getKeys();
        //        map1.getMap(1);
    }
}
