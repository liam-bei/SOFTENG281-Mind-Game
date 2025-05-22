package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;

public interface Strategy {
  Colour[] chooseColours(Colour[] playerMoves, Colour lastMove);
}
