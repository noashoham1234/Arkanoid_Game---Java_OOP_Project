package sprites;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import collision.Collidable;
import game.GameLevel;
import util.Velocity;
import geometry.Rectangle;
import geometry.Point;

import java.awt.Color;

public class Paddle implements Sprite, Collidable {
    private final biuoop.KeyboardSensor keyboard;
    private Rectangle rect;
    private final java.awt.Color color;
    private int speed;

    public Paddle(KeyboardSensor keyboard, Rectangle rect, java.awt.Color color, int speed){
        this.keyboard = keyboard;
        this.rect = rect;
        this.color = color;
        this.speed = speed;
    }



    public void moveLeft(){
        double x = this.rect.getUpperLeft().getX();
        double y = this.rect.getUpperLeft().getY();
        double newX = x - this.speed;

        // Don't cross left border (assume border block starts at x=20)
        if (newX < 20) {
            newX = 20;
        }

        this.rect = new Rectangle(new Point(newX, y), this.rect.getWidth(), this.rect.getHeight());
    }

    public void moveRight(){
        double x = this.rect.getUpperLeft().getX();
        double y = this.rect.getUpperLeft().getY();
        double newX = x + this.speed;

        // don't cross right border (screen width = 800, right border block starts at 780)
        double maxX = 780 - this.rect.getWidth();
        if (newX > maxX) {
            newX = maxX;
        }

        this.rect = new Rectangle(new Point(newX, y), this.rect.getWidth(), this.rect.getHeight());
    }

    //sprites.Sprite
    @Override
    public void timePassed(){
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    // sprites.Sprite: draw paddle
    @Override
    public void drawOn(DrawSurface d){
        int x = (int) this.rect.getUpperLeft().getX();
        int y = (int) this.rect.getUpperLeft().getY();
        int w = (int) this.rect.getWidth();
        int h = (int) this.rect.getHeight();

        d.setColor(this.color);
        d.fillRectangle(x, y, w, h);

        d.setColor(Color.BLACK);
        d.drawRectangle(x, y, w, h);
    }

    // collision.Collidable
    @Override
    public Rectangle getCollisionRectangle(){
        return  this.rect;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity){
        double cpX = collisionPoint.getX();
        double left = this.rect.getUpperLeft().getX();
        double width = this.rect.getWidth();

        double dx = currentVelocity.getX();
        double dy = currentVelocity.getY();

        double speed = Math.sqrt(dx * dx + dy * dy);

        // Compute which region was hit
        double regionWidth = width / 5.0;
        double offset = cpX - left;

        int region = (int) (offset / regionWidth) + 1;
        if (region < 1) region = 1;
        if (region > 5) region = 5;

        // Choose bounce angle based on region
        double angle;
        switch (region) {
            case 1:
                angle = 300; // -60 degrees
                break;
            case 2:
                angle = 330; // -30 degrees
                break;
            case 3:
                // regular straight bounce: flip dy only
                return new Velocity(dx, -dy);
            case 4:
                angle = 30;  // +30
                break;
            case 5:
            default:
                angle = 60;  // +60
                break;
        }

        return Velocity.fromAngleAndSpeed(angle, speed);
    }

    // Add this paddle to the game.
    public void addToGame(GameLevel g){
        g.addSprite(this);
        g.addCollidable(this);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

}