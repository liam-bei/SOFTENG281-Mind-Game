package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.AvoidLast;
import nz.ac.auckland.se281.strategy.Random;

public class MediumAi extends Ai {
  public MediumAi() {
    setStrategy(new Random());
  }

  @Override
  public void checkStrategyUpdate(int round, boolean wonLastRound) {
    if (round == 2) {
      setStrategy(new AvoidLast());
    }
  }
}
