public class Point {
    double x;
    double y;
    // i have to provide the values of x and y during
    // the initialization

    Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
