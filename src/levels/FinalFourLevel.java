package levels;

import biuoop.DrawSurface;
import geometry.Point;
import geometry.Rectangle;
import sprites.Block;
import sprites.Sprite;
import util.Velocity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class FinalFourLevel implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 3;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        velocities.add(new Velocity(-4, -6));
        velocities.add(new Velocity(0, -6));
        velocities.add(new Velocity(4, -6));
        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return 8;
    }

    @Override
    public int paddleWidth() {
        return 90;
    }

    @Override
    public String levelName() {
        return "Final Four";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(new Color(30, 30, 120)); // כחול כהה
                d.fillRectangle(0, 0, 800, 600);

                // קווים דקורטיביים (גשם)
                d.setColor(Color.WHITE);
                for (int i = 0; i < 800; i += 20) {
                    d.drawLine(i, 0, i - 40, 600);
                }
            }

            @Override
            public void timePassed() {
                // רקע סטטי
            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();

        int startX = 50;
        int startY = 120;
        int blockWidth = 50;
        int blockHeight = 20;

        Color[] rowColors = {
                Color.GRAY,
                Color.RED,
                Color.YELLOW,
                Color.GREEN
        };

        for (int row = 0; row < 4; row++) {
            for (int i = 0; i < 15; i++) {
                int x = startX + i * blockWidth;
                int y = startY + row * blockHeight;

                blocks.add(new Block(
                        new Rectangle(new Point(x, y), blockWidth, blockHeight),
                        rowColors[row]
                ));
            }
        }

        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return blocks().size();
    }
}
