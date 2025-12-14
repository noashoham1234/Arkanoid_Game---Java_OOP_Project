package geometry;

import java.util.ArrayList;
import java.util.List;

public class Rectangle {
    private final Point upperLeft;
    private final double width;
    private final double height;

    // Create a new rectangle with location and width/height.
    public Rectangle(Point upperLeft, double width, double height){
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    private Line[] getRecLines(){
        Line[] lines = new Line[4];

        Point upperRight = new Point(upperLeft.getX() + width, upperLeft.getY());
        Point lowerRight = new Point(upperLeft.getX() + width, upperLeft.getY() + height);
        Point lowerLeft = new Point(upperLeft.getX() , upperLeft.getY() + height);

        Line top = new Line(upperLeft, upperRight);
        Line bottom = new Line(lowerLeft, lowerRight);
        Line right = new Line(upperRight, lowerRight);
        Line left = new Line(upperLeft, lowerLeft);

        lines[0] = top;
        lines[1] = right;
        lines[2] = bottom;
        lines[3] = left;

        return lines;

    }

    // Return a (possibly empty) List of intersection points
    // with the specified line.
    public java.util.List<Point> intersectionPoints(Line line){
        List<Point> interPoints = new ArrayList<>();
        Line[] lines = getRecLines();
        for (int i = 0;  i <  lines.length; i++) {
            Point p = lines[i].intersectionWith(line);
            if(p != null) {
                boolean isduplicate = false;
                for (Point point : interPoints) {
                    if (point.equals(p)) {
                        isduplicate = true;
                        break;
                    }
                }
                if (!isduplicate) {
                    interPoints.add(p);
                }
            }
        }
        return interPoints;
    }

    // Return the width and height of the rectangle
    public double getWidth(){
        return this.width;
    }

    public double getHeight(){
        return  this.height;
    }

    // Returns the upper-left point of the rectangle.
    public Point getUpperLeft(){
        return  this.upperLeft;
    }
}