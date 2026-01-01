package Ass1;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import geometry.Point;
import sprites.Ball;
import util.Velocity;

public class BouncingBallAnimation {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final  int RADIUS = 30;

    static private void drawAnimation(Point start, Velocity v) {
        GUI gui = new GUI("bouncing ball animation",WIDTH,HEIGHT);
        Sleeper sleeper = new Sleeper();
        Ball ball = new Ball( (int) start.getX(), (int) start.getY(), RADIUS, java.awt.Color.BLACK);
        ball.setVelocity(v);
        while (true) {
            ball.moveOneStep(WIDTH, HEIGHT);
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50);  // wait for 50 milliseconds.
        }
    }

    public static void main(String[] args) {
        BouncingBallAnimation b = new BouncingBallAnimation();

        if (args.length != 4) {
            System.out.println("Usage: java Ass1.BouncingBallAnimation <x> <y> <angle> <speed>");
            return;
        }

        try {
            double x = Double.parseDouble(args[0]);
            double y = Double.parseDouble(args[1]);
            double angle = Double.parseDouble(args[2]);
            double speed = Double.parseDouble(args[3]);

            //verify the ball starts in the window and not outside of it
            x = Math.min(Math.max(x, RADIUS), WIDTH - RADIUS);
            y = Math.min(Math.max(y, RADIUS), HEIGHT - RADIUS);

            Velocity v = Velocity.fromAngleAndSpeed(angle, speed);

            b.drawAnimation(new Point(x,y), v);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
        }

    }
}
