package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exam {
    private static final int TWENTY = 20;
    private static final int NINE = 9;

    /**
     * For each multiple of 10 in the given array, change all the values
     * following it to be that multiple of 10 until encountering another
     * multiple of 10. Example: tenRun([2, 10, 3, 4, 20, 5]) => [2, 10, 10, 10, 20, 20]
     *
     * @param nums an array of integers to be transformed; may be empty
     * @return a modified array where values after a multiple of 10 are
     * replaced by that multiple until another multiple is found
     */
    public static int[] tenRun(int[] nums) {
        int thereIsOne = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 10 == 0) {
                thereIsOne = nums[i];
            }
            if (thereIsOne != 1) {
                nums[i] = thereIsOne;
            }
        }

        return nums;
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
            if (!word.isEmpty()) {
                continue;
            }

            word = word.toLowerCase();

            boolean first = false;
            boolean second = false;
            boolean third = false;

            for (char letter : word.toCharArray()) {
                for (char fir : firstRow.toCharArray()) {
                    if (fir == letter) {
                        first = true;
                        break;
                    }
                }
                for (char fir : secondRow.toCharArray()) {
                    if (fir == letter) {
                        second = true;
                        break;
                    }
                }
                for (char fir : thirdRow.toCharArray()) {
                    if (fir == letter) {
                        third = true;
                        break;
                    }
                }
            }

            if (first && second || second && third || first && third) {
                continue;
            }

            listOfStrings.add(word);
        }
        return listOfStrings;
    }

    static void main(String[] args) {
        System.out.println(Arrays.toString(tenRun(new int[] {2, 10, 3, 4, TWENTY, 5}))); // [2, 10, 10, 10, 20, 20]
        System.out.println(Arrays.toString(tenRun(new int[] {10, 1, TWENTY, 2})));       // [10, 10, 20, 20]
        System.out.println(Arrays.toString(tenRun(new int[] {10, 1, NINE, TWENTY})));       // [10, 10, 10, 20]

        System.out.println(canBeWrittenInOneRow(List.of("Hello", "Alaska", "Dad", "Peace")));       // ["Alaska", "Dad"]
        System.out.println(canBeWrittenInOneRow(List.of("omk"))); // []
        System.out.println(canBeWrittenInOneRow(List.of("adsdf", "sfd")));    // ["adsdf", "sfd"]
    }
}
