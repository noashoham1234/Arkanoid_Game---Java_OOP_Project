package geometry;

public class Point {
    private final double x;
    private final double y;

    final static double Compar_threshold = 0.00001;

    // constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // distance -- return the distance of this point to the other point
    public double distance(Point other) {
        double x2 = other.x;
        double y2 = other.y;
        return Math.sqrt((this.x - x2) * (this.x - x2)
                + (this.y - y2) * (this.y - y2));
    }

    // equals -- return true is the points are equal, false otherwise
    public boolean equals(Point other) {
        boolean ans = false;
        if(Math.abs(other.x - this.x) < Compar_threshold && Math.abs(other.y - this.y) < Compar_threshold){
            ans = true;
        }
        return ans;
    }

    // Return the x and y values of this point
    public double getX() {
        return this.x;
    }
    public double getY() {
        return this.y;
    }

}