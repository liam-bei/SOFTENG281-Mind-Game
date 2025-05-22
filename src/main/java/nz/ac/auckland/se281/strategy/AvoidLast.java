package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLast implements Strategy {

  private Colour colour1;
  private Colour colour2;

  @Override
  public Colour[] chooseColours(Colour[] playerMoves, Colour lastMove) {
    this.colour1 = Colour.getRandomColourForAi();
    this.colour2 = Colour.getRandomColourExcluding(lastMove);
    return new Colour[] {colour1, colour2};
  }
}
