package ee.taltech.iti0202.introduction;

import java.util.Arrays;

public class Introduction {


    /**
     * Run tests.
     *
     * @param args Arguments from command line.
     */
    public static void main(String[] args) {
        Introduction introduction = new Introduction();
        System.out.println(introduction.howIsOutcome(3, 6)); // "bad"
        System.out.println(introduction.howIsOutcome(6, 7));

        int[] array = {9, 0, 24, -6, 3};
        System.out.println(Arrays.toString(introduction.findEvenNumbersArray(array))); // [0, 24, -6]

        System.out.println(introduction.countTripleChars("aaabbbabbb"));  // 3
        System.out.println(introduction.countTripleChars("aaa"));  // 1
        System.out.println(introduction.countTripleChars("aaaa"));  // 0
        System.out.println(introduction.countTripleChars("aaaabbbabbbcCc"));  // 2


        System.out.println(introduction.generateCollatzSequence(5)); // 6 -> [5, 16, 8, 4, 2, 1]
        System.out.println(introduction.generateCollatzSequence(20)); // 8 -> [20, 10, 5, 16, 8, 4, 2, 1]
        System.out.println(
                introduction.generateCollatzSequence(17)); // 13 -> [17, 52, 26, 13, 40, 20, 10, 5, 16, 8, 4, 2, 1]

        System.out.println(introduction.gcd(54, 24)); // 6
        System.out.println(introduction.gcd(-54, 24)); // 6
        System.out.println(introduction.gcd(0, 5)); // null
        System.out.println(introduction.gcd(null, 7)); // null

        System.out.println(Arrays.toString(
                introduction.addThreeVectors(new int[]{1, 2, 3}, new int[]{4, 5, 6}, new int[]{7, 8, 9})
        )); // [12, 15, 18]
    }

    /**
     * Method gets two numbers as parameters.
     * Method must answer if the given pair gives bad, normal or good outcome.
     * Outcome is "bad" if any of values is less than 5.
     * Outcome is "good" if one value equals doubled second value.
     * Outcome is "ok" if both values equal at least 5.
     * The priority is as follows: "bad", "good", "ok" (if several cases apply, take the higher / earlier).
     *
     * @param valueOne int
     * @param valueTwo int
     * @return String based on the values of valueOne and valueTwo
     */
    public String howIsOutcome(int valueOne, int valueTwo) {
        if (valueOne < 5 || valueTwo < 5) {
            return "bad";
        } else if (valueOne == 2 * valueTwo || valueTwo == 2 * valueOne) {
            return "good";
        } else {
            return "ok";
        }
    }

    /**
     * Method gets an array of numbers.
     * Return an array containing only even numbers of the given array.
     * If the given array does not contain any even numbers, return an empty array.
     * <p>
     * Try to solve it with only using arrays, try not to use dynamic collections (Lists)!
     *
     * @param numbers given array that contains numbers.
     * @return array of even numbers.
     */
    public int[] findEvenNumbersArray(int[] numbers) {
        int[] temp = new int[numbers.length];
        int lengthy = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                temp[i] = numbers[i];
                lengthy++;
            } else {
                temp[i] = 1;
            }
        }

        int[] temp2 = new int[lengthy];
        int county = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (temp[i] != 1) {
                temp2[county] = temp[i];
                county++;
            }
        }

        return temp2;
    }

    /**
     * Method gets one String as a parameter.
     * In a given string, count the number of characters that appear exactly three times in a row.
     *
     * @param word String
     * @return The number of triples
     */
    public int countTripleChars(String word) {
        if (word == null || word.isEmpty()) {
            return 0;
        }

        char lastChar = word.charAt(0);
        int lastCharCount = 0;
        int triples = 0;

        if (word.length() <= 2) {
            return triples;
        }

        for (int i = 1; i < word.length(); i++) {
            if (lastCharCount == 2 && lastChar != word.charAt(i)) {
                triples++;
            }

            if (word.charAt(i) == lastChar) {
                lastCharCount++;
            } else {
                lastChar = word.charAt(i);
                lastCharCount = 0;
            }

//            System.out.println(triples + " " + lastCharCount + " " + word.charAt(i));
        }

        if (lastCharCount == 2) {
            triples++;
        }

        return triples;
    }

    /**
     * Calculates the average of an array of integer values.
     *
     * @param values an array of integer values
     * @return the average
     */
    public double calculateAverageValue(int[] values) {
        double sum = 0;
        for (int i : values) {
            sum += i;
        }
        return sum / values.length;
    }

    /**
     * Calculate the length of a collatz sequence
     * If n is even, divide it by 2.
     * If n is odd, multiply it by 3 and add 1.
     * Repeat the process until n is 1.
     *
     * @param n starting positive number
     * @return collatz sequence
     */
    public int generateCollatzSequence(int n) {
        int county = 1;
        while (n > 1) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = n * 3 + 1;
            }
            county++;
        }
        return county;
    }

    /**
     * Calculate the greatest common divisor (GCD) using Euclid's algorithm.
     * The greatest common divisor of two integers is the largest number that divides them both without a remainder.
     * Euclid's algorithm uses the fact that if a and b are integers with a >= b > 0 then gcd(a, b) = gcd(b, a % b)
     * Therefore we can reduce the problem step by step until the remainder becomes 0.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the greatest common divisor of a and b or null if gcd can't be calculated
     */
    public Integer gcd(Integer a, Integer b) {
        if (a == null || b == null || a == 0 || b == 0) {
            return null;
        }

        if (a < 0) {
            a *= -1;
        }
        if (b < 0) {
            b *= -1;
        }

        int r;
        while (b > 0) {
            // a = q * b + r
            // b = q * r + v
            r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    /**
     * Add three vectors together. If there are any reasons that the vectors can't be added together, then return null.
     * In this function you are provided with a broken implementation, you need to fix the code.
     *
     * @param v1 first vector
     * @param v2 second vector
     * @param v3 third vector
     * @return sum of three vectors if vectors were valid, otherwise null
     */
    public int[] addThreeVectors(int[] v1, int[] v2, int[] v3) {
        if (v1 == null || v2 == null || v3 == null) {
            return null;
        }

        if (v1.length == v2.length && v2.length == v3.length) {
            int size = v1.length;
            int[] result = new int[size];

            for (int i = 0; i < size; i++) {
                result[i] = v1[i] + v2[i] + v3[i];
            }

            return result;
        } else {
            return null;
        }
    }
}
