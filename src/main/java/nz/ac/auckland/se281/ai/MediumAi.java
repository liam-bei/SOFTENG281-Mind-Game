package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.AvoidLastStrategy;
import nz.ac.auckland.se281.strategy.RandomStrategy;

public class MediumAi extends Ai {
  public MediumAi() {
    setStrategy(new RandomStrategy());
  }

  @Override
  public void checkStrategyUpdate(int round, boolean wonLastRound) {
    if (round == 2) {
      setStrategy(new AvoidLastStrategy());
    }
  }
}
