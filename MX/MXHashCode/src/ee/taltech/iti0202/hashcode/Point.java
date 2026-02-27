package ee.taltech.iti0202.hashcode;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Point {
    private int x;
    private int y;
    Set<Point>  pointSet = new HashSet<Point>();

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
