package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.AvoidLast;
import nz.ac.auckland.se281.strategy.LeastUsed;
import nz.ac.auckland.se281.strategy.Random;

public class HardAi extends Ai {
  // initially use Random strategy
  public HardAi() {
    setStrategy(new Random());
  }

  // change strategy to LeastUsed after 2 rounds then switch between LeastUsed and AvoidLast
  // depending on the outcome of the last round
  @Override
  public void checkStrategyUpdate(int round, boolean wonLastRound) {
    // if round is 1 or 2, stay with Random strategy
    if (round > 2) {
      // if round is 3, switch to LeastUsed strategy
      if (round == 3) {
        setStrategy(new LeastUsed());
      } else if (!wonLastRound) { // if round > 3 and lost last round, switch strategy
        if (getStrategy() instanceof LeastUsed) {
          setStrategy(new AvoidLast());
        } else {
          setStrategy(new LeastUsed());
        }
      }
    }
  }
}
