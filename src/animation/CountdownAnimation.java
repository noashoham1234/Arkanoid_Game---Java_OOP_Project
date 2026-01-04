package animation;

import biuoop.DrawSurface;
import sprites.SpriteCollection;
import java.awt.Color;

// The CountdownAnimation will display the given gameScreen, for numOfSeconds seconds, and on top of them it will show
// a countdown from countFrom back to 1, where each number will
// appear on the screen for (numOfSeconds / countFrom) seconds, before it is replaced with the next one.
public class CountdownAnimation implements Animation {
    private final SpriteCollection gameScreen;
    private final int countFrom;
    private final int totalFrames;
    private final int framesPerNumber;

    private int frameCounter;
    private boolean stop;

    public CountdownAnimation(double numOfSeconds, int countFrom, SpriteCollection gameScreen) {
        this.gameScreen = gameScreen;
        this.countFrom = countFrom;
        this.totalFrames = (int) (numOfSeconds * 60);
        this.framesPerNumber = this.totalFrames / (countFrom + 1);
        this.frameCounter = 0;
        this.stop = false;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        gameScreen.drawAllOn(d);

        int step = this.frameCounter / this.framesPerNumber;

        String text;
        if (step < this.countFrom) {
            text = String.valueOf(this.countFrom - step);
        } else if (step == this.countFrom) {
            text = "START!";
        } else {
            this.stop = true;
            return;
        }

        int fontSize = text.equals("START!") ? 40 : 50;

        int x = d.getWidth() / 2;
        int y = d.getHeight() / 2;

        // רקע אפור
        int rectWidth = text.equals("START!") ? 200 : 60;
        int rectHeight = 70;

        d.setColor(new Color(60, 60, 60));
        d.fillRectangle(x - rectWidth / 2, y - rectHeight / 2, rectWidth, rectHeight);

        // מסגרת
        d.setColor(Color.GRAY);
        d.drawRectangle(x - rectWidth / 2, y - rectHeight / 2, rectWidth, rectHeight);

        // טקסט
        d.setColor(Color.WHITE);
        d.drawText(
                x - (text.length() * 12),
                y + 15,
                text,
                fontSize
        );

        this.frameCounter++;

    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}