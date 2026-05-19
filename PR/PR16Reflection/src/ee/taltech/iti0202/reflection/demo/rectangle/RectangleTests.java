package ee.taltech.iti0202.reflection.demo.rectangle;

import ee.taltech.iti0202.reflection.annotations.DataProvider;
import ee.taltech.iti0202.reflection.annotations.MyTest;
import ee.taltech.iti0202.reflection.support.Assert;

public class RectangleTests {

    public static final int EIGHT = 8;
    public static final int FIFTEEN = 15;
    public static final int TWENTY = 20;

    /**
     * Supplies width, height, and area values for the rectangle test.
     *
     * @return rows of test arguments
     */
    @DataProvider("rectangleAreaCases")
    public Object[][] rectangleAreaCases() {
        return new Object[][]{
                {2, 3, 6},
                {5, 4, TWENTY},
                {EIGHT, 1, EIGHT},
                {3, 5, FIFTEEN}
        };
    }

    /**
     * Example of a parameterized test that is executed once per each provider row.
     *
     * @param width    the rectangle width
     * @param height   the rectangle height
     * @param expected the expected rectangle area
     */
    @MyTest(groups = {"data"}, dataProvider = "rectangleAreaCases")
    public void calculatesRectangleArea(int width, int height, int expected) {
        Assert.equals(Rectangle.area(width, height), expected);
    }
}
