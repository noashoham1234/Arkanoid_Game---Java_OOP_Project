package sprites;

import biuoop.DrawSurface;
import util.Counter;

import java.awt.*;

public class ScoreIndicator implements Sprite{
    private Counter score;

    public ScoreIndicator(Counter score){
        this.score = score;
    }

    @Override
    public void drawOn(DrawSurface d){
        d.setColor(Color.BLACK);
        d.drawText(350, 15, "Score: " + score.getValue(), 15);
    }

    @Override
    public void timePassed() {
        // nothing
    }
}
