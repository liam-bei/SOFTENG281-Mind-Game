package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.Random;

public class HardAi extends Ai {
  public HardAi() {
    setStrategy(new Random());
  }
}
