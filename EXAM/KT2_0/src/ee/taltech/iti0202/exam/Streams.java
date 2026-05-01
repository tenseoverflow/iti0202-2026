package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public final class Streams {

    /**
     * Returns all words from the given list that are STRICTLY longer than minLength.
     * <p>
     * Rules:
     * - Return an empty list if the input list is null.
     * - Null elements in the list are ignored.
     * - The result preserves the original order of matching elements.
     * <p>
     * Example:
     * longerThan(["hi", "hey", "hello", "hola"], 3) -> ["hello", "hola"]
     *
     * @param words     list of words (may be null, may contain null elements)
     * @param minLength lower bound (exclusive)
     * @return list of words whose length is strictly greater than minLength
     */
    public static List<String> longerThan(List<String> words, int minLength) {
        if (words == null) {
            return new ArrayList<>();
        }

        List<String> formattedList = words.stream().filter(Objects::nonNull).toList();

        return formattedList.stream().filter(word -> minLength < word.length()).toList();
    }

    /**
     * Returns the average character length of the words in the given list.
     * <p>
     * Rules:
     * - Return 0.0 if the input list is null.
     * - Null elements in the list are ignored.
     * - Return 0.0 if after ignoring nulls the list is empty.
     * - Empty strings count as length 0.
     * <p>
     * Example:
     * averageLength(["hi", "hello", "hey"]) -> (2 + 5 + 3) / 3.0 = 3.333...
     *
     * @param words list of words (may be null, may contain null elements)
     * @return average length of valid words, or 0.0
     */
    public static double averageLength(List<String> words) {
        if (words == null || words.isEmpty()) {
            return 0.0;
        }

        List<String> formattedList = words.stream().filter(Objects::nonNull).toList();
        Integer theSum = formattedList.stream().map(String::length).reduce(0, Integer::sum);
        return (double) theSum / formattedList.size();
    }

    /**
     * Groups words by their anagram key. Two words are anagrams if they contain
     * the same characters with the same frequencies. The anagram key is a word's
     * characters sorted alphabetically.
     * <p>
     * Rules:
     * - Return an empty map if the input list is null.
     * - Null and empty string elements are ignored.
     * - Comparison is case-sensitive ("Tea" and "tea" are NOT anagrams).
     * <p>
     * Example:
     * ["eat", "tea", "tan", "ate", "nat", "bat"] ->
     * {"aet"=["eat","tea","ate"], "ant"=["tan","nat"], "abt"=["bat"]}
     *
     * @param words list of words (may be null, may contain null/empty elements)
     * @return map from anagram key to list of words matching that key
     */
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        if (words == null || words.isEmpty()) {
            return Map.of();
        }

        var formattedWords = words.stream().filter(Objects::nonNull).filter(word -> !word.isBlank()).toList();

        return formattedWords.stream().collect(Collectors.groupingBy(Streams::functionHelper));
    }

    private static String functionHelper(String word) {
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static void main(String[] args) {
        // longerThan
        System.out.println(longerThan(List.of("hi", "hey", "hello", "hola"), 3)); // [hello, hola]
        System.out.println(longerThan(List.of("abc", "abcd", "ab"), 3));          // [abcd]
        System.out.println(longerThan(Arrays.asList(null, "hi", null, "hey"), 1)); // [hi, hey]
        System.out.println(longerThan(null, 2));                                   // []

        // averageLength
        System.out.println(averageLength(List.of("hi", "hello", "hey")));          // 3.333...
        System.out.println(averageLength(Arrays.asList(null, "hello", null, "hey"))); // 4.0
        System.out.println(averageLength(List.of()));                              // 0.0
        System.out.println(averageLength(null));                                   // 0.0

        // groupAnagrams
        System.out.println(groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
        // {aet=[eat, tea, ate], ant=[tan, nat], abt=[bat]}
        System.out.println(groupAnagrams(Arrays.asList("eat", null, "", "tea"))); // {aet=[eat, tea]}
        System.out.println(groupAnagrams(List.of("Tea", "tea", "aet")));          // {Tae=[Tea], aet=[tea, aet]}
        System.out.println(groupAnagrams(null));                                   // {}
        System.out.println(groupAnagrams(List.of()));                              // {}
    }
}
