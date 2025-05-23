package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy {
  @Override
  public Colour[] chooseColours(Colour[] playerMoves, Colour lastMove) {
    int red = 0;
    int blue = 0;
    int yellow = 0;
    int green = 0;

    // Count the number of times each colour has been used
    for (Colour colour : playerMoves) {
      if (colour == Colour.RED) {
        red++;
      } else if (colour == Colour.BLUE) {
        blue++;
      } else if (colour == Colour.YELLOW) {
        yellow++;
      } else if (colour == Colour.GREEN) {
        green++;
      }
    }

    // Find the least used colour
    Colour minColour = Colour.RED;
    int minCount = red;
    if (green < minCount) {
      minCount = green;
      minColour = Colour.GREEN;
    }
    if (blue < minCount) {
      minCount = blue;
      minColour = Colour.BLUE;
    }
    if (yellow < minCount) {
      minCount = yellow;
      minColour = Colour.YELLOW;
    }
    return new Colour[] {Colour.getRandomColourForAi(), minColour};
  }
}
