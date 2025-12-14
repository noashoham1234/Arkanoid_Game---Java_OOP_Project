package sprites;

import biuoop.DrawSurface;
import collision.Collidable;
import game.Game;
import util.Velocity;
import geometry.Rectangle;
import geometry.Point;

import java.awt.*;

public class Block implements Collidable, Sprite {
    private final double EPS = 0.0001;

    private Rectangle block;
    private java.awt.Color color;

    public Block (Rectangle rect, java.awt.Color color){
        this.block = rect;
        this.color = color;
    }

    @Override
    public void timePassed() {
        // blocks do nothing
    }

    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillRectangle(
                (int) block.getUpperLeft().getX(),
                (int) block.getUpperLeft().getY(),
                (int) block.getWidth(),
                (int) block.getHeight()
        );

        d.setColor(Color.black);
        d.drawRectangle(
                (int) block.getUpperLeft().getX(),
                (int) block.getUpperLeft().getY(),
                (int) block.getWidth(),
                (int) block.getHeight()
        );
    }

    @Override
    public Rectangle getCollisionRectangle(){
       return  this.block;
    }

    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity){
        double dx = currentVelocity.getX();
        double dy = currentVelocity.getY();
        double cpX = collisionPoint.getX();
        double cpY = collisionPoint.getY();

        double left = this.block.getUpperLeft().getX();
        double right = left + this.block.getWidth();
        double top = this.block.getUpperLeft().getY();
        double bottom = top + this.block.getHeight();

        if (Math.abs(cpX - left) < EPS || Math.abs(cpX - right) < EPS) {
            dx = -dx;
        }

        if (Math.abs(cpY - top) < EPS || Math.abs(cpY - bottom) < EPS) {
            dy = -dy;
        }

        return new Velocity(dx, dy);
    }

    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

}





