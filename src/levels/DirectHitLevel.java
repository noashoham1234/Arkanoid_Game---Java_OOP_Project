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

public class DirectHitLevel implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 1;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> v = new ArrayList<>();
        v.add(new Velocity(0, -5));
        return v;
    }

    @Override
    public int paddleSpeed() {
        return 7;
    }

    @Override
    public int paddleWidth() {
        return 100;
    }

    @Override
    public String levelName() {
        return "Direct Hit";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.BLACK);
                d.fillRectangle(0, 0, 800, 600);
            }

            @Override
            public void timePassed() {
                // לא עושים כלום
            }
        };

    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        blocks.add(
                new Block(
                        new Rectangle(new Point(390, 150), 20, 20),
                        Color.RED
                )
        );
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 1;
    }
}
