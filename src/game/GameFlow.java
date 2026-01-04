package game;

import animation.Animation;
import animation.AnimationRunner;
import animation.KeyPressStoppableAnimation;
import animation.EndScreen;
import biuoop.KeyboardSensor;
import levels.LevelInformation;
import util.Counter;

import java.util.List;

public class GameFlow {

    private AnimationRunner runner;
    private KeyboardSensor keyboard;
    private Counter score;

    public GameFlow(AnimationRunner runner, KeyboardSensor keyboard) {
        this.runner = runner;
        this.keyboard = keyboard;
        this.score = new Counter();
    }

    public void runLevels(List<LevelInformation> levels) {

        boolean playerLost = false;

        for (LevelInformation levelInfo : levels) {

            boolean restartLevel = true;

            while (restartLevel) {

                GameLevel level = new GameLevel(
                        levelInfo,
                        runner,
                        keyboard,
                        score
                );

                level.initialize();
                level.run();

                if (level.getBallCounter().getValue() == 0) {
                    // נגמרו כדורים → אותו שלב מחדש
                    restartLevel = true;
                    playerLost = true;
                } else {
                    // שלב הושלם
                    restartLevel = false;
                    playerLost = false;
                }
            }

            if (playerLost) {
                break;
            }
        }

        // מסך סיום
        Animation endScreen;
        if (playerLost) {
            endScreen = new EndScreen("Game Over", score);
        } else {
            endScreen = new EndScreen("You Win!", score);
        }

        runner.run(
                new KeyPressStoppableAnimation(
                        keyboard,
                        KeyboardSensor.SPACE_KEY,
                        endScreen
                )
        );
    }
}
