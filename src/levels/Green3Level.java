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

public class Green3Level implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 2;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        velocities.add(new Velocity(-4, -5));
        velocities.add(new Velocity(4, -5));

        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return 7;
    }

    @Override
    public int paddleWidth() {
        return 150;
    }

    @Override
    public String levelName() {
        return "Pastel Garden";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(new Color(44, 197, 112));
                d.fillRectangle(0, 0, 800, 600);
            }

            @Override
            public void timePassed() {
            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();

        int blockWidth = 48;
        int blockHeight = 20;
        int gap = 6;

        int startY = 150;

        Color[] pastelColors = {
                new Color(255, 179, 186), // ורוד
                new Color(255, 223, 186), // כתום
                new Color(255, 255, 186), // צהוב
                new Color(186, 255, 201), // ירוק
                new Color(186, 225, 255)  // כחול
        };

        for (int row = 0; row < 5; row++) {
            int blocksInRow = 10 - row;

            int rowWidth = blocksInRow * blockWidth + (blocksInRow - 1) * gap;
            int startX = (800 - rowWidth) / 2;

            for (int i = 0; i < blocksInRow; i++) {
                int x = startX + i * (blockWidth + gap);
                int y = startY + row * (blockHeight + gap);

                blocks.add(new Block(
                        new Rectangle(new Point(x, y), blockWidth, blockHeight),
                        pastelColors[row]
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
