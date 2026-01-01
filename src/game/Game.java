package game;

import biuoop.DrawSurface;
import biuoop.GUI;
import collision.Collidable;
import listeners.BallRemover;
import listeners.BlockRemover;
import listeners.ScoreTrackingListener;
import sprites.*;
import geometry.Point;
import geometry.Rectangle;
import util.Counter;

import java.awt.Color;

public class Game {
     private final SpriteCollection sprites;
     private final GameEnvironment environment;
     private final GUI gui;
     private Counter blockCounter;
     private Counter ballCounter;
    private Counter score;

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

       // PrintingHitListener printer = new PrintingHitListener();
        this.blockCounter = new Counter();
        BlockRemover blockRemover = new BlockRemover(this, blockCounter);

        this.ballCounter = new Counter();
        BallRemover ballRemover = new BallRemover(this, ballCounter);

        this.score =  new Counter();
        ScoreTrackingListener scoreTrackingListener = new ScoreTrackingListener(score);

        // קירות
        Block top = new Block(
                new Rectangle(new Point(0, 0), 800, 20),
                java.awt.Color.GRAY);

        Block left = new Block(
                new Rectangle(new Point(0, 0), 20, 600),
                java.awt.Color.GRAY);

        Block right = new Block(
                new Rectangle(new Point(780, 0), 20, 600),
                java.awt.Color.GRAY);

        // הוספת המסגרת למשחק
        top.addToGame(this);
        left.addToGame(this);
        right.addToGame(this);

        ScoreIndicator scoreIndicator = new ScoreIndicator(this.score);
        this.addSprite(scoreIndicator);

        // בלוק למטה שאם הכדור נוגע בו הכדור נמחק
        Block deathRegion = new Block(
                new Rectangle(new Point(0, 580), 800, 20),
                Color.GRAY
        );

        // הוספת האיזור שמתים בו למשחק ול listener
        deathRegion.addHitListener(ballRemover);
        deathRegion.addToGame(this);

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

        // סופרים כמה בלוקים יש
        int totalBlocks = 0;
        for (int row = 0; row < colors.length; row++) {
            totalBlocks += (12 - row);
        }

        // בוחרים בלוק אחד אקראי שיהיה killing block
        int killingIndex = (int) (Math.random() * totalBlocks);
        int currentIndex = 0;

        for (int row = 0; row < colors.length; row++) {

            int numBlocks = 12 - row;

            for (int i = 0; i < numBlocks; i++) {

                int x = 20 + i * 60;
                int y = startY + row * 30;

                boolean isKillingBlock = (currentIndex == killingIndex);
                Color blockColor = isKillingBlock ? Color.BLACK : colors[row];

                Block block = new Block(
                        new Rectangle(new Point(x, y), 55, 20),
                        blockColor
                );

                if (isKillingBlock) {
                    block.addHitListener(ballRemover); // הורג כדור
                } else {
                    block.addHitListener(blockRemover); // נעלם
                    block.addHitListener(scoreTrackingListener); // ניקוד
                }

                block.addToGame(this);
                blockCounter.increase(1);

                currentIndex++;
            }
        }

        // כדור
//        Ball ball = new Ball(new Point(400, 350), 8, Color.BLACK);
//        ball.setVelocity(5, -4);
//        ball.setGameEnvironment(this.environment);
//        ball.addToGame(this);

        // הוספת 3 כדורים למשחק
        for (int i = 0; i < 3; i++) {
            Ball ball = new Ball(new Point(400 + i * 30, 350), 8, Color.BLACK);
            ball.setVelocity(5 - i, -4);
            ball.setGameEnvironment(this.environment);
            ball.addToGame(this);

            ballCounter.increase(1);
        }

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

        while (blockCounter.getValue() > 0 && ballCounter.getValue() > 0) {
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

        if (blockCounter.getValue() == 0) {
            this.score.increase(100);
        }
        this.gui.close();

    }



}
