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

public class WideEasyLevel implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 8;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> v = new ArrayList<>();
        v.add(new Velocity(-4, -4));
        v.add(new Velocity(0, -5));
        v.add(new Velocity(4, -4));
        v.add(new Velocity(-2, -2));
        v.add(new Velocity(0, -3));
        v.add(new Velocity(2, -2));
        v.add(new Velocity(-6, -6));
        v.add(new Velocity(6, -6));


        return v;
    }

    @Override
    public int paddleSpeed() {
        return 6;
    }

    @Override
    public int paddleWidth() {
        return 600;
    }

    @Override
    public String levelName() {
        return "Wide Easy";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            public void drawOn(DrawSurface d) {
                d.setColor(new Color(200, 230, 255));
                d.fillRectangle(0, 0, 800, 600);

                // שמש
                d.setColor(Color.YELLOW);
                d.fillCircle(700, 80, 50);

                // עננים
                d.setColor(Color.WHITE);
                d.fillCircle(100, 100, 30);
                d.fillCircle(130, 90, 40);
                d.fillCircle(160, 100, 30);
            }

            public void timePassed() {}
        };
    }

//    public Sprite getBackground() {
//        return new Sprite() {
//            @Override
//            public void drawOn(biuoop.DrawSurface d) {
//                d.setColor(Color.CYAN);
//                d.fillRectangle(0, 0, 800, 600);
//            }
//            @Override
//            public void timePassed() { }
//        };
//    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        int y = 250;
        for (int i = 0; i < 10; i++) {
            blocks.add(new Block(
                    new Rectangle(new Point(50 + i * 70, y), 60, 20),
                    Color.YELLOW
            ));
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 10;
    }
}
