package ee.taltech.iti0202.reflection.demo.calculator;

public class Calculator {

    /**
     * Returns the sum of two integers.
     *
     * @param first  the first addend
     * @param second the second addend
     * @return the sum
     */
    public int add(int first, int second) {
        return first + second;
    }

    /**
     * Divides one integer by another.
     *
     * @param dividend the value to divide
     * @param divisor  the value to divide by
     * @return the division result
     */
    public int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("divisor must not be zero");
        }
        return dividend / divisor;
    }
}
