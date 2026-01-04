package listeners;


import game.GameLevel;
import sprites.Ball;
import sprites.Block;
import util.Counter;

public class BallRemover implements HitListener{
    private final GameLevel game;
    private final Counter remainingBalls;

    public BallRemover(GameLevel game, Counter remainingBalls){
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        this.remainingBalls.decrease(1);

    }
}
