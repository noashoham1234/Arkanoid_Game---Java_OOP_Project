package listeners;

import game.GameLevel;
import util.Counter;
import sprites.Ball;
import sprites.Block;

// a BlockRemover is in charge of removing blocks from the game, as well as keeping count
// of the number of blocks that remain.
public class BlockRemover implements HitListener {
    private final GameLevel game;
    private final Counter remainingBlocks;

    public BlockRemover(GameLevel game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    // Blocks that are hit should be removed from the game.
    // Remember to remove this listener from the block that is being removed from the game.
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeFromGame(game);
        this.remainingBlocks.decrease(1);
        beingHit.removeHitListener(this);

    }
}