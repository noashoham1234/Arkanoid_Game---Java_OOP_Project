package animation;

import biuoop.DrawSurface;
import util.Counter;

import java.awt.*;

public class EndScreen implements Animation {
    private String message;
    private Counter score;

    public EndScreen(String message, Counter score) {
        this.message = message;
        this.score = score;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.fillRectangle(0, 0, 800, 600);

        d.setColor(Color.WHITE);
        d.drawText(200, 250, message, 40);
        d.drawText(250, 320, "Final Score: " + score.getValue(), 32);
    }

    @Override
    public boolean shouldStop() {
        return false; // נעצור בעזרת KeyPressStoppableAnimation
    }
}
