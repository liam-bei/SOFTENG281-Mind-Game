package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.Random;

public class MediumAi extends Ai {
  public MediumAi() {
    setStrategy(new Random());
  }
}
