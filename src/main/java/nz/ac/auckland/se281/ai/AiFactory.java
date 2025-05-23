package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  // Create an AI instance based on the given difficulty
  public static Ai createAi(Difficulty difficulty) {
    switch (difficulty) {
      case EASY:
        return new EasyAi();
      case MEDIUM:
        return new MediumAi();
      case HARD:
        return new HardAi();
      default:
        return null;
    }
  }
}
