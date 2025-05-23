package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements Strategy {
  @Override
  public Colour[] chooseColours(Colour[] playerMoves, Colour lastMove) {
    Colour colour1 = Colour.getRandomColourForAi();
    Colour colour2 = Colour.getRandomColourForAi();
    return new Colour[] {colour1, colour2};
  }
}
