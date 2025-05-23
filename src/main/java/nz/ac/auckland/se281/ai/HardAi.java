package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.AvoidLast;
import nz.ac.auckland.se281.strategy.LeastUsed;
import nz.ac.auckland.se281.strategy.Random;

public class HardAi extends Ai {
  public HardAi() {
    setStrategy(new Random());
  }

  // change strategy to LeastUsed after 2 rounds then switch between LeastUsed and AvoidLast
  // depending on the outcome of the last round
  @Override
  public void checkStrategyUpdate(int round, boolean wonLastRound) {
    if (round > 2) {
      if (round == 3) {
        setStrategy(new LeastUsed());
      } else if (!wonLastRound) {
        if (getStrategy() instanceof LeastUsed) {
          setStrategy(new AvoidLast());
        } else {
          setStrategy(new LeastUsed());
        }
      }
    }
  }
}
