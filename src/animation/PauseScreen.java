package animation;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import sprites.SpriteCollection;

import java.awt.*;

public class PauseScreen implements Animation {
     private SpriteCollection gameScreen;

    public PauseScreen(SpriteCollection gameScreen) {
        this.gameScreen = gameScreen;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        gameScreen.drawAllOn(d);

        // מסך כהה מעל המשחק
        d.setColor(new Color(75, 75, 75));
        d.fillRectangle(100, 100, d.getWidth()-200, d.getHeight()-250);

        // כותרת
        d.setColor(Color.WHITE);
        d.drawText(d.getWidth() / 2 - 150, d.getHeight() / 2 - 40,
                "Gamed Paused!", 40);

        // הסבר
        d.drawText(d.getWidth() / 2 - 150, d.getHeight() / 2 + 10,
                "Press SPACE to continue...", 24);

    }

    @Override
    public boolean shouldStop() { return false; }
}