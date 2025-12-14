package geometry;

public class Line {
    private final Point start;
    private final Point end;

    // constructors
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Line(double x1, double y1, double x2, double y2) {
      this.start = new Point(x1,y1);
      this.end = new Point(x2,y2);
    }

    // Return the length of the line
    public double length() {
        return this.start.distance(this.end);
    }

    // Returns the middle point of the line
    public Point middle() {
        double x = (this.start.getX() + this.end.getX())/2;
        double y = (this.start.getY() + this.end.getY())/2;
        Point middle = new Point(x,y);
        return middle;
    }

    // Returns the start point of the line
    public Point start() {
        return this.start;
    }

    // Returns the end point of the line
    public Point end() {
        return this.end;
    }

    // Returns true if the lines intersect, false otherwise
    public boolean isIntersecting(Line other) {
        boolean ans = intersectionWith(other) != null;
        return ans;
    }

    //Returns an array of slope, b parameter, and 1 - if the line is vertical 0 - if it isn't.
    private double[] InterFormula(Point start, Point end){
        double[] arr = new double[3];

        double x1 = start.getX();
        double y1 = start.getY();
        double x2 = end.getX();
        double y2 = end.getY();

        if(x1 == x2) {
            arr[0] = Double.POSITIVE_INFINITY;
            arr[1] = x1;
            arr[2] = 1;
            return  arr;
        }

        double m = (y2 - y1)/(x2 - x1);
        double b = y1 - (m*x1);
        arr[0] = m;
        arr[1] = b;
        arr[2] = 0;
        return arr;
    }

    // Returns the intersection point if the lines intersect,
    // and null otherwise.
    public Point intersectionWith(Line other) {

        if (this.equals(other)) {
            return null;
        }

        double[] func1 = InterFormula(this.start, this.end);
        double[] func2 = InterFormula(other.start, other.end);

        if(func1[2] == 1 && func2[2] == 1) {
            return null;
        }
        double x, y;

        if(func1[2] == 1){
            x = func1[1];
            y = (func2[0] * x) + func2[1];

        }else if (func2[2] == 1){
            x = func2[1];
            y = (func1[0] * x) + func1[1];

        }else{
            if(func1[0] == func2[0]) {
                return null;

            }
            x = (func2[1] - func1[1])/(func1[0] - func2[0]);
            y = (func1[0] * x) + func1[1];
        }

        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxX2 = Math.max(other.start.getX(), other.end.getX());
        double minX2 = Math.min(other.start.getX(), other.end.getX());
        double maxY2 = Math.max(other.start.getY(), other.end.getY());
        double minY2 = Math.min(other.start.getY(), other.end.getY());

        if(x > maxX1 || x > maxX2 || x < minX1 || x < minX2
                || y > maxY1 || y > maxY2 || y < minY1 || y < minY2){
            return null;
        }

        Point inter = new Point(x,y);
        return inter;

    }


    // equals -- return true is the lines are equal, false otherwise
    public boolean equals(Line other) {
        if(other.start != null && other.end != null) {
            if ((this.start.equals(other.start) && this.end.equals(other.end))
                    || (this.start.equals(other.end) && this.end.equals(other.start))) {
                return true;
            }
        }
        return false;
    }

    // If this line does not intersect with the rectangle, return null.
    // Otherwise, return the closest intersection point to the
    // start of the line.
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        java.util.List<Point> interPoints = rect.intersectionPoints(this);

        if (interPoints == null || interPoints.isEmpty()) {
            return null;
        }

        Point closest = interPoints.get(0);
        double minDis = closest.distance(this.start);

        for (Point p : interPoints) {
            double dis = p.distance(this.start);
            if (dis < minDis) {
                minDis = dis;
                closest = p;
            }
        }

        return closest;
    }


}