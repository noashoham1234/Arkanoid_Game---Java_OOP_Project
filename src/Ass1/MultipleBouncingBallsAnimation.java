package Ass1;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import sprites.Ball;
import util.Velocity;

import java.awt.*;

public class MultipleBouncingBallsAnimation {
        private static final int WIDTH = 400;
        private static final int HEIGHT = 400;

        public static void main(String[] args) {
            GUI gui = new GUI("multiple bouncing balls",WIDTH,HEIGHT);
            Sleeper sleeper = new Sleeper();
            java.util.Random rand = new java.util.Random();
            Ball[] balls = new Ball[args.length];

            for(int i = 0; i< args.length; i++) {
                int size = Integer.parseInt(args[i]);

                // מיקום אקראי בתוך החלון
                double x = rand.nextInt(WIDTH - 2 * size) + size; // לא ליד הקיר
                double y = rand.nextInt(HEIGHT - 2 * size) + size;

                // מהירות אקראית: כדורים גדולים יותר נעים לאט
                double speed = (size > 50) ? 1 : Math.max(1, 10.0 / size);
                double angle = rand.nextInt(360); // זווית אקראית

                Color color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
                Ball ball = new Ball((int)x, (int)y, size, color);
                ball.setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
                balls[i] = ball;
            }

            while (true) {
                DrawSurface d = gui.getDrawSurface();
                for (Ball ball : balls) {
                    ball.moveOneStep(WIDTH, HEIGHT);
                    ball.drawOn(d);
                }
                gui.show(d);
                sleeper.sleepFor(50);
            }

        }

}

