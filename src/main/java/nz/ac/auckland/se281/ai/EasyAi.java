package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.RandomStrategy;

public class EasyAi extends Ai {
  public EasyAi() {
    setStrategy(new RandomStrategy());
  }
}
