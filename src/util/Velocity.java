package util;

import geometry.Point;

// util.Velocity specifies the change in position on the `x` and the `y` axes.
public class Velocity {
    private final double x;
    private final double y;

    // constructor
    public Velocity(double dx, double dy){
        this.x = dx;
        this.y = dy;
    }

    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.sin(Math.toRadians(angle));
        double dy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    // Take a point with position (x,y) and return a new point
    // with position (x+dx, y+dy)
    public Point applyToPoint(Point p){
        return new Point((p.getX() + this.x), (p.getY() + this.y));
    }
}