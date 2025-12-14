package game;

import biuoop.DrawSurface;
import biuoop.GUI;
import collision.Collidable;
import listeners.BlockRemover;
import listeners.PrintingHitListener;
import sprites.*;
import geometry.Point;
import geometry.Rectangle;
import util.Counter;

import java.awt.Color;

public class Game {
     private SpriteCollection sprites;
     private GameEnvironment environment;
     private GUI gui;
    private Counter blockCounter;


    public Game(){
        this.gui = new GUI("Arkanoid", 800, 600);
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
    }

    public void addCollidable(Collidable c){
        this.environment.addCollidable(c);
    }

    public void addSprite( Sprite s){
        this.sprites.addSprite(s);
    }

    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }


    public void initialize() {

//        PrintingHitListener printer = new PrintingHitListener();
        this.blockCounter = new Counter();
        BlockRemover blockRemover = new BlockRemover(this, blockCounter);


        // קירות
        Block top = new Block(
                new Rectangle(new Point(0, 0), 800, 20),
                java.awt.Color.GRAY);

        Block bottom = new Block(
                new Rectangle(new Point(0, 580), 800, 20),
                java.awt.Color.GRAY);

        Block left = new Block(
                new Rectangle(new Point(0, 0), 20, 600),
                java.awt.Color.GRAY);

        Block right = new Block(
                new Rectangle(new Point(780, 0), 20, 600),
                java.awt.Color.GRAY);

        // הוספת הבלוקים למשחק
        top.addToGame(this);
        bottom.addToGame(this);
        left.addToGame(this);
        right.addToGame(this);

        // בלוקים במשחק
        Color[] colors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                Color.GREEN,
                Color.BLUE,
                Color.MAGENTA,
                Color.PINK,
                Color.WHITE
        };


        int startY = 100;

        for (int row = 0; row < colors.length; row++) {

            int numBlocks = 12 - row;

            for (int i = 0; i < numBlocks; i++) {

                int x = 20 + i * 60;

                Block block = new Block(
                        new Rectangle(new Point(x, startY + row * 30), 55, 20),
                        colors[row]
                );

                // הוספת הבלוקים למערך כדי שאם יפגע בהם הכדור נדע והוספתם למשחק עצמו
//                block.addHitListener(printer);
                block.addHitListener(blockRemover);
                block.addToGame(this);
                blockCounter.increase(1);
            }
        }

        // כדור
        Ball ball = new Ball(new Point(400, 350), 8, Color.BLACK);
        ball.setVelocity(5, -4);
        ball.setGameEnvironment(this.environment);
        ball.addToGame(this);

        // להוסיף פדדל
        Paddle paddle = new Paddle(gui.getKeyboardSensor(),
                new Rectangle(new Point(350, 560), 100, 15),
                java.awt.Color.ORANGE);
        paddle.addToGame(this);
    }


    public void run() {
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;

        while (blockCounter.getValue() > 0) {
            long startTime = System.currentTimeMillis();

            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);

            this.sprites.notifyAllTimePassed();

            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }

        this.gui.close();
    }



}
