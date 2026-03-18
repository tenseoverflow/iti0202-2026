package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exam {

    /**
     * Normalizes numbers in an Integer array and returns a primitive int array.
     *
     * The method must:
     * - Return an empty int[] if the input array is null
     * - Ignore null elements inside the array
     * - Replace all negative values with 0
     * - Keep 0 and positive numbers unchanged
     * - Preserve the original order of non-null elements
     *
     * Examples:
     * [5, -3, 2] -> [5, 0, 2]
     * [null, 3, -1] -> [3, 0]
     * null -> []
     *
     * @param numbers input array (may be null, may contain null values)
     * @return primitive int[] array with normalized values (negatives replaced by 0)
     */
    public int[] normalizeNegativesToZero(Integer[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return new int[0];
        }

        int nullCount = 0;
        for (Integer i : numbers) {
            if (i == null) {
                nullCount++;
            }
        }

        int newArrayCount = 0;
        int[] newArray = new int[numbers.length - nullCount];
        for (Integer number : numbers) {
            if (number == null) {
                continue;
            }
            if (number < 0) {
                newArray[newArrayCount] = 0;
            } else {
                newArray[newArrayCount] = number;
            }
            newArrayCount++;
        }

        return newArray;
    }

    /**
     * Finds the most frequent words in a list.
     *
     * The method must:
     * - Return an empty List if the input list is null
     * - Ignore null elements inside the list
     * - Treat words as case-sensitive (e.g. "Java" and "java" are different)
     * - Return all words that have the maximum frequency
     * - Preserve the order of first appearance when returning multiple winners
     *
     * Examples:
     * ["a", "b", "a"] -> ["a"]
     * ["x", "y", "x", "y"] -> ["x", "y"]
     * [null, "a", null, "b", "a"] -> ["a"]
     * [null, null] -> []
     * null -> []
     *
     * @param words input list (may be null; may contain null values)
     * @return list of words that have the maximum frequency
     */
    public List<String> mostFrequentWords(List<String> words) {
        if (words == null) {
            return new ArrayList<>();
        }
        Map<String, Integer> temp = new HashMap<>();
        for (String word : words) {
            if (word == null) {
                continue;
            }
            if (temp.containsKey(word)) {
                temp.put(word, temp.get(word) + 1);
            } else {
                temp.put(word, 1);
            }
        }

        if (temp.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> maxList = new ArrayList<>();

        int maxValue = Collections.max(temp.values());

        for (Map.Entry<String, Integer> entry : temp.entrySet()) {
            if (entry.getValue().equals(maxValue)) {
                maxList.add(entry.getKey());
            }
        }

        return maxList;
    }

    public static void main(String[] args) {
        Exam exercise = new Exam();

        Integer[] example1 = {5, -3, 2};
        Integer[] example2 = {null, 3, -1};
        Integer[] example3 = {-10, -1, null, 0};
        Integer[] example4 = null;

        System.out.println(Arrays.toString(exercise.normalizeNegativesToZero(example1))); // [5, 0, 2]
        System.out.println(Arrays.toString(exercise.normalizeNegativesToZero(example2))); // [3, 0]
        System.out.println(Arrays.toString(exercise.normalizeNegativesToZero(example3))); // [0, 0, 0]
        System.out.println(Arrays.toString(exercise.normalizeNegativesToZero(example4))); // []

        System.out.println(exercise.mostFrequentWords(Arrays.asList("a", "b", "a"))); // [a]
        System.out.println(exercise.mostFrequentWords(Arrays.asList("x", "y", "x", "y"))); // [x, y]
        System.out.println(exercise.mostFrequentWords(Arrays.asList(null, "a", null, "b", "a"))); // [a]
        System.out.println(exercise.mostFrequentWords(Arrays.asList(null, null))); // []
        System.out.println(exercise.mostFrequentWords(null)); // []
    }

}

