package Ass1;

import geometry.Point;

public class Line2 {
    private Point start;
    private Point end;

    private static final double EPS = 1e-7;

    private static boolean newEqual(double a, double b){
        return  Math.abs(a-b) < EPS;
    }

    private static boolean inRange(double m, double a, double b) {
        double min = Math.min(a, b) - EPS;
        double max = Math.max(a, b) + EPS;
        return (m >= min && m <= max);
    }

    private static boolean inPointRange(Point p, Point a, Point b) {
        return (inRange(p.getX(), a.getX(), b.getX()) && inRange(p.getY(), a.getY(), b.getY()));
    }

    // constructors
    public Line2(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Line2(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1,y1);
        this.end = new Point(x2,y2);
    }

    // Return the length of the line
    public double length() {
        return this.start.distance(this.end);
    }

    // Returns the middle point of the line
    public Point middle() {
        double x = (this.start.getX() + this.end.getX())/2.0;
        double y = (this.start.getY() + this.end.getY())/2.0;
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
    public boolean isIntersecting(Line2 other) {
        boolean ans = true;
        if(intersectionWith(other) == null){
            ans = false;
        }
        return ans;
    }

    private double[] InterFormula(Point start, Point end){
        double[] arr = new double[3];

        double x1 = start.getX();
        double y1 = start.getY();
        double x2 = end.getX();
        double y2 = end.getY();

        if(newEqual(x1, x2)) {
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
    public Point intersectionWith(Line2 other) {

        if (this.equals(other)) {
            return null;
        }

        double[] func1 = InterFormula(this.start, this.end);
        double[] func2 = InterFormula(other.start, other.end);

        if(func1[2] == 1 && func2[2] == 1) {
            if(!newEqual(func1[1], func2[1])){
                return null;
            }
            if (inPointRange(this.start, other.start, other.end)) return this.start;
            if (inPointRange(this.end, other.start, other.end)) return this.end;
            if (inPointRange(other.start, this.start, this.end))  return other.start;
            if (inPointRange(other.end, this.start, this.end))  return other.end;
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
            if(newEqual(func1[0], func2[0])) {
                if(!newEqual(func1[1], func2[1])) {
                    return null;
                }
                if (inPointRange(this.start, other.start, other.end)) return this.start;
                if (inPointRange(this.end,   other.start, other.end)) return this.end;
                if (inPointRange(other.start, this.start, this.end))  return other.start;
                if (inPointRange(other.end,   this.start, this.end))  return other.end;
                return null;

            }
            x = (func2[1] - func1[1])/(func1[0] - func2[0]);
            y = (func1[0] * x) + func1[1];
        }

        Point inter = new Point(x, y);
        if (!inPointRange(inter, this.start, this.end))  return null;
        if (!inPointRange(inter, other.start, other.end)) return null;

        return inter;
    }


    // equals -- return true is the lines are equal, false otherwise
    public boolean equals(Line2 other) {
        boolean ans = false;
        while(other.start != null && other.end != null) {
            if ((this.start.equals(other.start) && this.end.equals(other.end))
                    || (this.start.equals(other.end) && this.end.equals(other.start))) {
                ans = true;
            }
        }
        return ans;
    }

}