package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.LeastUsed;
import nz.ac.auckland.se281.strategy.Random;

public class HardAi extends Ai {
  public HardAi() {
    setStrategy(new Random());
  }

  @Override
  public void checkStrategyUpdate(int round) {
    if (round > 2) {
      setStrategy(new LeastUsed());
    }
  }
}
