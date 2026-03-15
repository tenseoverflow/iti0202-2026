package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exam {

    /**
     * For each multiple of 10 in the given array,
     * change all the values following it to be that multiple of 10,
     * until encountering another multiple of 10.
     * <br>
     * So {2, 10, 3, 4, 20, 5} yields {2, 10, 10, 10, 20, 20}.
     * <p>
     * tenRun([2, 10, 3, 4, 20, 5]) => [2, 10, 10, 10, 20, 20] <br>
     * tenRun([10, 1, 20, 2]) => [10, 10, 20, 20] <br>
     * tenRun([10, 1, 9, 20]) => [10, 10, 10, 20]
     * <p/>
     */
    public static int[] tenRun(int[] nums) {
        int thereIsOne = 0;
        int[] copyOfNums = nums;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 10 == 0) {
                thereIsOne = nums[i];
            }
            if (thereIsOne != 0) {
                copyOfNums[i] = thereIsOne;
            }
        }

        return copyOfNums;
    }

    /**
     * Determine whether a words can be typed using only one row of the keyboard. Return words that can be.
     *
     * @param words - Words to check. Determine whether a word can be typed using only one row of the keyboard.
     *              Words CANNOT be empty. word.length() > 0.
     * @return words that can be typed using only one row of the keyboard.
     */
    public static List<String> canBeWrittenInOneRow(List<String> words) {
        final String firstRow = "qwertyuiop";
        final String secondRow = "asdfghjkl";
        final String thirdRow = "zxcvbnm";

        var listOfStrings = new ArrayList<String>();
        for (String word : words) {
            word = word.toLowerCase();

            boolean first = false;
            boolean second = false;
            boolean third = false;

            if (word.contains(firstRow)) {
                first = true;
            }
            if (word.contains(secondRow)) {
                if (first) {
                    continue;
                }
                second = true;
            }
            if (word.contains(thirdRow)) {
                if (first || second) {
                    continue;
                }
                third = true;
            }
            if (first || second || third) {
                listOfStrings.add(word);
            }
        }
        return listOfStrings;
    }

    static void main(String[] args) {
        System.out.println(Arrays.toString(tenRun(new int[] {2, 10, 3, 4, 20, 5}))); // [2, 10, 10, 10, 20, 20]
        System.out.println(Arrays.toString(tenRun(new int[] {10, 1, 20, 2})));       // [10, 10, 20, 20]
        System.out.println(Arrays.toString(tenRun(new int[] {10, 1, 9, 20})));       // [10, 10, 10, 20]

        System.out.println(canBeWrittenInOneRow(List.of("Hello", "Alaska", "Dad", "Peace")));       // ["Alaska", "Dad"]
        System.out.println(canBeWrittenInOneRow(List.of("omk"))); // []
        System.out.println(canBeWrittenInOneRow(List.of("adsdf", "sfd")));    // ["adsdf", "sfd"]
    }
}
