package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategy.Strategy;

public abstract class Ai {
  protected Strategy strategy;

  public void setStrategy(Strategy strategy) {
    this.strategy = strategy;
  }

  public Strategy getStrategy() {
    return this.strategy;
  }

  public Colour[] chooseColours(Colour[] playerMoves, Colour lastMove) {
    return this.strategy.chooseColours(playerMoves, lastMove);
  }

  public void checkStrategyUpdate(int round, boolean wonLastRound) {}
}
