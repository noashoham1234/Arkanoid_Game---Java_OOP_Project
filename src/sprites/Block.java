package sprites;

import biuoop.DrawSurface;
import collision.Collidable;
import game.GameLevel;
import listeners.HitListener;
import listeners.HitNotifier;
import util.Velocity;
import geometry.Rectangle;
import geometry.Point;

import java.awt.*;
import java.util.ArrayList;

public class Block implements Collidable, Sprite, HitNotifier {

    private final Rectangle block;
    private final java.awt.Color color;
    private final ArrayList<HitListener> hitListeners;


    public Block (Rectangle rect, java.awt.Color color){
        this.block = rect;
        this.color = color;
        this.hitListeners = new ArrayList<>();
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

    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        ArrayList<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    @Override
    public Velocity hit(Ball hitter,Point collisionPoint, Velocity currentVelocity){
        double dx = currentVelocity.getX();
        double dy = currentVelocity.getY();
        double cpX = collisionPoint.getX();
        double cpY = collisionPoint.getY();

        double left = this.block.getUpperLeft().getX();
        double right = left + this.block.getWidth();
        double top = this.block.getUpperLeft().getY();
        double bottom = top + this.block.getHeight();

        double EPS = 0.0001;

        if (Math.abs(cpX - left) < EPS || Math.abs(cpX - right) < EPS) {
            dx = -dx;
        }

        if (Math.abs(cpY - top) < EPS || Math.abs(cpY - bottom) < EPS) {
            dy = -dy;
        }

        this.notifyHit(hitter);

        return new Velocity(dx, dy);
    }

    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }

    @Override // Add hl as a listener to hit events.
    public void addHitListener(HitListener hl){
        this.hitListeners.add(hl);
    }

    @Override
    // Remove hl from the list of listeners to hit events.
    public void removeHitListener(HitListener hl){
        this.hitListeners.remove(hl);
    }



}





