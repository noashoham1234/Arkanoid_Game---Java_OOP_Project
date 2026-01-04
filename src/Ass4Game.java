import animation.AnimationRunner;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import game.GameFlow;
import game.GameLevel;
import levels.*;

import java.util.List;

public class Ass4Game {
    public static void main(String[] args) {
        GUI gui = new GUI("Arkanoid", 800, 600);
        AnimationRunner runner = new AnimationRunner(gui, 60);
        KeyboardSensor keyboard = gui.getKeyboardSensor();

        GameFlow flow = new GameFlow(runner, keyboard);

        List<LevelInformation> levels = List.of(
                new DirectHitLevel(),
                new WideEasyLevel(),
                new Green3Level(),
                new FinalFourLevel()
        );

        flow.runLevels(levels);
        gui.close();
    }
}

