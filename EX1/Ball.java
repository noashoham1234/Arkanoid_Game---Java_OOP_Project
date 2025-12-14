import biuoop.DrawSurface;
import biuoop.GUI;

public class Ball {
    private final int size;
    private final java.awt.Color color;
    private Point location;
    private Velocity v;

    // constructor
    public Ball(Point center, int r, java.awt.Color color){
        this.location = center;
        this.size = r;
        this.color = color;
    }

    public Ball(int x, int y, int r, java.awt.Color color){
        Point center = new Point(x, y);
        this.location = center;
        this.size = r;
        this.color = color;
    }

    // accessors
    public int getX(){
        return (int) this.location.getX();
    }
    public int getY(){
        return (int) this.location.getY();
    }
    public int getSize(){
        return this.size;
    }
    public java.awt.Color getColor(){
        return this.color;
    }

    // draw the ball on the given DrawSurface
    public void drawOn(DrawSurface surface){
        surface.setColor(this.color);
        surface.fillCircle(getX(), getY(), size);
    }

    public void setVelocity(Velocity v){
        this.v = v;
    }

    public void setVelocity(double dx, double dy){
        this.v = new Velocity(dx, dy);
    }

    public Velocity getVelocity(){
        return this.v;
    }

    //calculations for a window
    public void moveOneStep(int width, int height) {
        double nextX = this.location.getX() + this.v.getX();
        double nextY = this.location.getY() + this.v.getY();

        if(nextX + size > width || nextX - size < 0){
            this.v = new Velocity(-this.v.getX(), this.v.getY());
        }
        if(nextY + size > height|| nextY - size < 0){
            this.v = new Velocity(this.v.getX(), -this.v.getY());
        }
        this.location = this.v.applyToPoint(this.location);
    }

    //calculations for a frame or a box so that the ball won't jump out
    public void moveOneStep(int left, int top, int right, int bottom) {
        double nextX = this.location.getX() + this.v.getX();
        double nextY = this.location.getY() + this.v.getY();

        if (nextX + size > right || nextX - size < left) {
            this.v = new Velocity(-this.v.getX(), this.v.getY());
        }
        if (nextY + size > bottom || nextY - size < top) {
            this.v = new Velocity(this.v.getX(), -this.v.getY());
        }
        this.location = this.v.applyToPoint(this.location);
    }

}
