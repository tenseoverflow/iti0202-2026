package ee.taltech.iti0202.datastructures;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DataStructures {

    private final Map<String, List<Integer>> students = new HashMap<>();

    /**
     * The given String is a sentence with some words.
     * There is only a single whitespace between every word and no punctuation marks.
     * There are no capital letters in input string.
     * <p>
     * Return the longest word from the input sentence.
     * <p>
     * If there is more than one word with the same length, return the word which comes first alphabetically.
     * <p>
     * Hints:
     * 1) You can split words into an array using "str.split()"
     * 2) You can compare string lexicographically using "compareTo" method
     *
     * @param sentence input String to find the longest words
     * @return the longest String from input
     */
    public static String findLongestWord(final String sentence) {
        String[] sentenceSplit = sentence.split(" ");

        String longestWord = "";
        for (String i : sentenceSplit) {
            if ((longestWord.compareTo(i) > 0 && longestWord.length() == i.length())
                    || longestWord.length() < i.length()) {
                longestWord = i;
            }
        }

        return longestWord;
    }

    /**
     * Classic count the words exercise.
     * <p>
     * From input count all the words and collect results to map.
     *
     * @param sentence array of strings, can't be null.
     * @return map containing all word to count mappings.
     */
    public static Map<String, Integer> wordCount(final String[] sentence) {
        Map<String, Integer> sentenceLengths = new HashMap<>();

        for (String i : sentence) {
            if (sentenceLengths.containsKey(i)) {
                sentenceLengths.replace(i, sentenceLengths.get(i) + 1);
            } else {
                sentenceLengths.put(i, 1);
            }
        }

        return sentenceLengths;
    }

    /**
     * Loop over the given list of strings to build a resulting list of strings like this:
     * when a string appears the 2nd, 4th, 6th, etc. time in the list, append the string to the result.
     * <p>
     * Return the empty list if no string appears a 2nd time.
     * <p>
     * Use map to count times that the string has appeared.
     *
     * @param words input list to filter
     * @return list of strings matching criteria
     */
    public static List<String> onlyEvenWords(final List<String> words) {
        List<String> evenWords = new ArrayList<>();

        List<String> onceWord = new ArrayList<>();

        for (String i : words) {
            if (onceWord.contains(i)) {
                onceWord.remove(i);

                evenWords.add(i);
            } else {
                onceWord.add(i);
            }
        }

        return evenWords;
    }

    /**
     * Filter out the duplicates from the given list of strings.
     *
     * @param words input list to filter
     * @return list of strings matching criteria
     */
    public static List<String> filterDuplicates(final List<String> words) {
        Set<String> setWords = new HashSet<>(words);

        return new ArrayList<>(setWords);
    }

    /**
     * Filter out the duplicates from the given list of strings.
     * The order of words must stay the same as
     * in the given list of strings.
     * <p>
     * E.g. ["a", "a", "a", "b", "d", "d", "c"]
     * turns into ["a", "b", "d", "c"]
     *
     * @param words input list to filter
     * @return list of strings matching criteria
     */
    public static List<String> filterDuplicatesPreserveOrder(final List<String> words) {
        Set<String> setWords = new LinkedHashSet<>(words);

        return new ArrayList<>(setWords);
    }

    /**
     * Imagine that you have 10 books on your desk stacked on top of each other.
     * You want to get the 5th book counting from the top of the stack.
     * In order to do that, you need to remove the first four books from the top,
     * one by one, until the 5th book is on top. You can then grab it.
     * <p>
     * Given a stack of books, return nth book from the top of the stack.
     * If n is larger than the number of books, return an empty string.
     * <p>
     * NB! The method is expected to modify the given stack.
     *
     * @param books a stack of books
     * @param n     the number of the book counting from the top of the stack
     * @return the book matching the criteria
     */
    public static String getNthBookFromStack(final Deque<String> books, final int n) {
        String poppedBook = "";

        for (int i = 1; i < (n + 1); i++) {
            if (books.isEmpty()) {
                return "";
            }
            poppedBook = books.pop();
        }

        return poppedBook;
    }

    /**
     * There is a great coffee shop nearby. There are always queues of
     * clients waiting to make an order (alreadyInQueue). The shop
     * announces that it is going to close in 'remainingTime' minutes.
     * Suddenly, more people rush to the shop (newClients).
     * <p>
     * Each client is served in 1 minute. This method simulates the queue:
     * all new clients join the end of the existing queue, and then clients
     * are served one by one until the shop closes.
     * <p>
     * Returns the number of the last client who is served before closing.
     * If no client was served on the last minute, return null.
     * <p>
     * NB! The numbers of the clients are not necessary sequential. E.g. client1
     * can have a number 10 and client2 - number 3.
     * <p>
     * NB! You must work with the provided Deque 'alreadyInQueue'.
     * Creating a new queue for processing data is not allowed in this task!
     *
     * @param alreadyInQueue clients already waiting in queue (client numbers)
     * @param newClients     clients who join after the closing announcement (client numbers)
     * @param remainingTime  time until the shop closes (minutes)
     * @return the number of the client who is served last
     */
    public static Integer whoIsLastClient(final Deque<Integer> alreadyInQueue, final Deque<Integer> newClients,
                                          final int remainingTime) {
        alreadyInQueue.addAll(newClients);

        Integer lastClient = 0;
        for (int i = 0; i < remainingTime; i++) {
            if (alreadyInQueue.isEmpty()) {
                return null;
            }

            lastClient = alreadyInQueue.pop();
        }

        return lastClient;
    }

    /**
     * You are given a List of Strings, i.e. [dom, ilk, 89o]
     * You have to convert it into a String, i.e. "dom-ilk-890"
     * The purpose of this task is to teach you StringBuilder
     *
     * @param words list
     * @return single string of dash-separated words
     */
    public static String formatWithStringBuilder(final List<String> words) {
        StringBuilder newString = new StringBuilder();

        for (int i = 0; i < words.size(); i++) {
            newString.append(words.get(i));
            if (i != (words.size() - 1)) {
                newString.append("-");
            }
        }

        return newString.toString();
    }

    /**
     * Main.
     *
     */
    static void main() {
        System.out.println(findLongestWord("nimi on salastatud"));  // "salastatud"
        System.out.println(findLongestWord("aaa bbbbb"));  // "bbbbb"
        System.out.println(findLongestWord("hello ahllo")); // "ahllo"

        System.out.println(wordCount(new String[] {})); // empty
        System.out.println(wordCount(new String[] {"eggs", "SPAM", "eggs", "bacon", "SPAM", "bacon", "SPAM"}));
        // {bacon=2, eggs=2, SPAM=3}

        System.out.println(onlyEvenWords(Arrays.asList("foo", "bar", "baz", "baz", "bar", "foo")));
        // [baz, bar, foo] any order

        System.out.println(onlyEvenWords(Arrays.asList("a", "b", "b", "a"))); // [b, a] any order
        System.out.println(onlyEvenWords(Arrays.asList("eggs", "bacon", "SPAM", "ham", "SPAM", "SPAM"))); // [SPAM]

        System.out.println(filterDuplicates(Arrays.asList("a", "b", "a", "c", "b")));   // [a, b, c]
        System.out.println(filterDuplicatesPreserveOrder(Arrays.asList("a", "a", "a", "b", "d", "d", "c")));
        // [a, b, d, c]

        Deque<String> books = new ArrayDeque<>();
        books.push("Book1");
        books.push("Book2");
        books.push("Book3");
        books.push("Book4");
        books.push("Book5");
        System.out.println(getNthBookFromStack(books, 3));  // "Book3"
        System.out.println(getNthBookFromStack(books, 1));  // "Book2"
        System.out.println(getNthBookFromStack(books, 5));  // ""

        Deque<Integer> alreadyInQueue = new ArrayDeque<>(Arrays.asList(1, 2, 3));
        Deque<Integer> newClients = new ArrayDeque<>(Arrays.asList(4, 5));
        System.out.println(whoIsLastClient(alreadyInQueue, newClients, 4)); // 4

        alreadyInQueue = new ArrayDeque<>(Arrays.asList(1, 2, 3));
        System.out.println(whoIsLastClient(alreadyInQueue, newClients, 10));    // null

        System.out.println(formatWithStringBuilder(List.of("xx"))); // xx
        System.out.println(formatWithStringBuilder(List.of("xx", "yy", "zz"))); // xx-yy-zz

        DataStructures dataStructures = new DataStructures();

        dataStructures.addStudent("Ago:5");
        dataStructures.addStudent("Martin:0:2:7");
        dataStructures.addStudent("Margo:3:4:5");
        dataStructures.addStudent("Cheater:6:-1");

        System.out.println(dataStructures.getStudentGrades("Ago")); // [5]
        System.out.println(dataStructures.getStudentGrades("Martin")); // [0, 2]
        System.out.println(dataStructures.getStudentGrades("Margo")); // [3, 4, 5]
        System.out.println(dataStructures.getStudentGrades("Cheater")); // []

        System.out.println(dataStructures.getStudentNameWithLargestGradeSum()); // Margo
    }

    /**
     * Method to save student's name and grades (use a Map here).
     * You should filter out the grades that are not in range [0; 5].
     *
     * @param studentInfo String with a pattern (name:grade:grade:grade:...)
     */
    public void addStudent(final String studentInfo) {
        List<String> studentInfoSplit = new ArrayList<>(List.of(studentInfo.split(":")));

        String studentName = studentInfoSplit.getFirst();

        List<Integer> studentGradeList = students.getOrDefault(studentName, new ArrayList<>());

        List<Integer> goodGrades = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5));
        for (String i : studentInfoSplit.subList(1, studentInfoSplit.size())) {
            if (i != null && !i.isEmpty() && i.matches("-?\\d+") && goodGrades.contains(Integer.valueOf(i))) {
                studentGradeList.add(Integer.valueOf(i));
            }
        }

        students.put(studentName, studentGradeList);
    }

    /**
     * Method to get student's grades.
     * Return the student's grades by his/hers name.
     * If there is no student with the given name, return an empty list.
     *
     * @param name String students name
     * @return a list of student's grades.
     */
    public List<Integer> getStudentGrades(final String name) {
        if (students.get(name) == null || students.get(name).isEmpty()) {
            return new ArrayList<>();
        }

        return students.get(name);
    }

    /**
     * Method to find a student with the largest sum of grades.
     * If there are multiple students with the same sum, return the last one.
     *
     * @return the name of the student whose grades make for the largest sum
     */
    public String getStudentNameWithLargestGradeSum() {
        String biggestName = "";
        int biggestCount = 0;
        for (Map.Entry<String, List<Integer>> i : students.entrySet()) {
            int count = 0;
            for (Integer j : i.getValue()) {
                count += j;
            }

            if (count > biggestCount) {
                biggestCount = count;
                biggestName = i.getKey();
            }
        }
        return biggestName;
    }
}
