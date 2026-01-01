package listeners;


import game.Game;
import sprites.Ball;
import sprites.Block;
import util.Counter;

public class BallRemover implements HitListener{
    private final Game game;
    private final Counter remainingBalls;

    public BallRemover(Game game, Counter remainingBalls){
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        this.remainingBalls.decrease(1);

    }
}
