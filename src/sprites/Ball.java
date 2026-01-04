package sprites;

import biuoop.DrawSurface;
import collision.Collidable;
import collision.CollisionInfo;
import game.GameLevel;
import game.GameEnvironment;
import geometry.Line;
import geometry.Point;
import util.Velocity;

public class Ball implements Sprite {
    private final int size;
    private final java.awt.Color color;
    private Point location;
    private Velocity v;
    private GameEnvironment gameEnvironment;

    // constructor
    public Ball(Point center, int r, java.awt.Color color){
        this.location = center;
        this.size = r;
        this.color = color;
    }

    public Ball(int x, int y, int r, java.awt.Color color){
        this.location = new Point(x, y);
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

    public void setGameEnvironment(GameEnvironment env) {
        this.gameEnvironment = env;
    }

    @Override
    public void timePassed() {
        moveOneStep();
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

    private void moveWithinBounds(double left, double top, double right, double bottom) {
        double nextX = this.location.getX() + v.getX();
        double nextY = this.location.getY() + v.getY();

        // Check horizontal collision
        double EPS = 0.0001;

        if (nextX + size > right - EPS) {
            v = new Velocity(-Math.abs(v.getX()), v.getY());
        } else if (nextX - size < left + EPS) {
            v = new Velocity(Math.abs(v.getX()), v.getY());
        }

        // Check vertical collision
        if (nextY + size > bottom - EPS) {
            v = new Velocity(v.getX(), -Math.abs(v.getY()));
        } else if (nextY - size < top + EPS) {
            v = new Velocity(v.getX(), Math.abs(v.getY()));
        }

        // Apply updated velocity
        location = v.applyToPoint(location);
    }

    //calculations for a full window
    public void moveOneStep(int width, int height) {
        moveWithinBounds(0, 0, width, height);
    }

    //calculations for a frame or a box so that the ball won't jump out
    public void moveOneStep(int left, int top, int right, int bottom) {
        moveWithinBounds(left, top, right, bottom);
    }

    public void moveOneStep() {
        // 1. compute the trajectory
        Point nextPoint = this.v.applyToPoint(this.location);
        Line trajectory = new Line(this.location, nextPoint);

        // 2. ask the game environment for the closest collision
        CollisionInfo info = this.gameEnvironment.getClosestCollision(trajectory);

        // 2.1 If no collision — move normally
        if (info == null) {
            this.location = nextPoint;
            return;
        }

        // 2.2 Collision exists!
        Point collisionPoint = info.collisionPoint();
        Collidable obj = info.collisionObject();

        // 2.2.2 Move the ball slightly before the collision point
        double adjustX = this.v.getX() * 0.01;  // small step before the wall
        double adjustY = this.v.getY() * 0.01;

        this.location = new Point(
                collisionPoint.getX() - adjustX,
                collisionPoint.getY() - adjustY
        );

        // 2.2.3 notify the object & 2.2.4 update velocity
        this.v = obj.hit(this, collisionPoint, this.v);
    }

    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }

    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
    }



}
