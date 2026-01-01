package Ass1;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import sprites.Ball;
import util.Velocity;

import java.awt.Color;
import java.util.Random;

public class MultipleFramesBouncingBallsAnimation {
    private static final int WIDTH = 700;
    private static final int HEIGHT = 600;

    public static void main(String[] args) {
        GUI gui = new GUI("Multiple Frames Bouncing Balls", WIDTH, HEIGHT);
        DrawSurface d;
        Sleeper sleeper = new Sleeper();
        Random rand = new Random();

        int mid = args.length / 2;
        Ball[] grayBalls = new Ball[mid];
        Ball[] yellowBalls = new Ball[args.length - mid];

        int grayX = 50, grayY = 50, graySize = 450;
        int yellowX = 450, yellowY = 450, yellowSize = 150;

        // First half ov the balls in the gray frame
        for (int i = 0; i < mid; i++) {
            int size = Integer.parseInt(args[i]);
            double x = grayX + size + rand.nextInt(graySize - 2 * size);
            double y = grayY + size + rand.nextInt(graySize - 2 * size);
            double speed = Math.max(1, 10.0 / size);
            double angle = rand.nextInt(360);
            Color color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));

            Ball b = new Ball((int) x, (int) y, size, color);
            b.setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
            grayBalls[i] = b;
        }

        // Secound half ov the balls in the yellow frame
        for (int i = mid; i < args.length; i++) {
            int size = Integer.parseInt(args[i]);
            double x = yellowX + size + rand.nextInt(yellowSize - 2 * size);
            double y = yellowY + size + rand.nextInt(yellowSize - 2 * size);
            double speed = Math.max(1, 10.0 / size);
            double angle = rand.nextInt(360);
            Color color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));

            Ball b = new Ball((int) x, (int) y, size, color);
            b.setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
            yellowBalls[i - mid] = b;
        }

        while (true) {
            d = gui.getDrawSurface();

            d.setColor(Color.GRAY);
            d.fillRectangle(grayX, grayY, graySize, graySize);
            for (Ball ball : grayBalls) {
                ball.moveOneStep(grayX, grayY, grayX + graySize, grayY + graySize);
                ball.drawOn(d);
            }

            d.setColor(Color.YELLOW);
            d.fillRectangle(yellowX, yellowY, yellowSize, yellowSize);
            for (Ball ball : yellowBalls) {
                ball.moveOneStep(yellowX, yellowY, yellowX + yellowSize, yellowY + yellowSize);
                ball.drawOn(d);
            }

            gui.show(d);
            sleeper.sleepFor(50);
        }
    }
}
