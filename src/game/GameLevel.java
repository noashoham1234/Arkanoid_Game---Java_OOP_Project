package game;

import animation.*;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import collision.Collidable;
import levels.LevelInformation;
import listeners.BallRemover;
import listeners.BlockRemover;
import listeners.ScoreTrackingListener;
import sprites.*;
import geometry.Point;
import geometry.Rectangle;
import util.Counter;
import util.Velocity;

import java.awt.Color;

public class GameLevel implements Animation {
    private AnimationRunner runner;
    private boolean running;
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private Counter blockCounter;
    private Counter ballCounter;
    private Counter score;
    private KeyboardSensor keyboard;
    private LevelInformation levelInfo;

     public GameLevel(LevelInformation levelInfo, AnimationRunner runner, KeyboardSensor keyboard, Counter score) {
        this.levelInfo = levelInfo;
        this.runner = runner;
        this.keyboard = keyboard;
        this.score = score;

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

        ScoreTrackingListener scoreTrackingListener = new ScoreTrackingListener(score);

        Sprite background = levelInfo.getBackground();
        this.addSprite(background);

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

        this.blockCounter.increase(this.levelInfo.numberOfBlocksToRemove());


        int x = 400;
        int y = 540; // מעל הפדל


        for (Velocity v : this.levelInfo.initialBallVelocities()) {
            assert levelInfo.initialBallVelocities().size() == levelInfo.numberOfBalls();
            Ball ball = new Ball(new Point(x, y), 8, Color.WHITE);
            ball.setVelocity(v);
            ball.setGameEnvironment(this.environment);
            ball.addToGame(this);
            this.ballCounter.increase(1);
        }

        Paddle paddle = new Paddle(
                this.keyboard,
                new Rectangle(
                        new Point(400 - this.levelInfo.paddleWidth() / 2, 560),
                        this.levelInfo.paddleWidth(),
                        15
                ),
                Color.ORANGE,
                5
        );
        paddle.setSpeed(this.levelInfo.paddleSpeed());
        paddle.addToGame(this);

        // בלוק למטה שאם הכדור נוגע בו הכדור נמחק
        Block deathRegion = new Block(
                new Rectangle(new Point(0, 580), 800, 20),
                Color.GRAY
        );

        // הוספת האיזור שמתים בו למשחק ול listener
        deathRegion.addHitListener(ballRemover);
        deathRegion.addToGame(this);


        this.levelInfo.blocks();
        this.levelInfo.initialBallVelocities();
        this.levelInfo.paddleWidth();
        this.levelInfo.levelName();
    }

    @Override
    public boolean shouldStop() {
        return !this.running;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        sprites.drawAllOn(d);
        sprites.notifyAllTimePassed();

        if (blockCounter.getValue() == 0 || ballCounter.getValue() == 0) {
            running = false;
        }

        if (this.keyboard.isPressed("p") || this.keyboard.isPressed("פ")) {
            runner.run(
                    new KeyPressStoppableAnimation(
                            keyboard,
                            KeyboardSensor.SPACE_KEY,
                            new PauseScreen(this.sprites)
                    )
            );
        }
    }

    public Counter getBallCounter() {
        return this.ballCounter;
    }


    public void run() {
//        this.createBallsOnTopOfPaddle(); // or a similar method
        this.running = true;
        this.runner.run(new CountdownAnimation(2, 3, this.sprites));
        this.runner.run(this);
    }

}
