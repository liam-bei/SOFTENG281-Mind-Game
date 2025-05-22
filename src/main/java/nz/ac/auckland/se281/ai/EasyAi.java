package nz.ac.auckland.se281.ai;

import nz.ac.auckland.se281.strategy.Random;

public class EasyAi extends Ai {
  public EasyAi() {
    this.strategy = new Random();
  }
}
