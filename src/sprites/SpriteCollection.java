package sprites;

import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

public class SpriteCollection {
    private final List<Sprite> sprites = new ArrayList<>();

    public void addSprite(Sprite s) {
        sprites.add(s);
    }

    public void removeSprite(Sprite s) {
        this.sprites.remove(s);
    }


    public void drawAllOn(DrawSurface d) {
        List<Sprite> spritesCopy = new ArrayList<>(this.sprites);

        for (Sprite s : spritesCopy) {
            s.drawOn(d);
        }
    }

    public void notifyAllTimePassed() {
        List<Sprite> spritesCopy = new ArrayList<>(this.sprites);

        for (Sprite s : spritesCopy) {
            s.timePassed();
        }
    }
}
