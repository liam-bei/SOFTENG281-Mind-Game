package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  // Create an AI instance based on the given difficulty
  public static Ai createAi(Difficulty difficulty) {
    switch (difficulty) { // use switch statement to create the correct AI instance
      case EASY:
        return new EasyAi();
      case MEDIUM:
        return new MediumAi();
      case HARD:
        return new HardAi();
      default: // if the difficulty input is invalid, return null
        return null;
    }
  }
}
