package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private String playerName;
  private int round;
  private int numRounds;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.playerName = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(playerName);
    this.round = 1;
    this.numRounds = numRounds;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(round, numRounds);
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    while (true) {
      String input = Utils.scanner.nextLine();
      String[] inputs = input.split(" ");
      if (inputs.length != 2) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }
      Colour chosenColour = Colour.fromInput(inputs[0]);
      Colour guessedColour = Colour.fromInput(inputs[1]);
      if (chosenColour == null || guessedColour == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      } else {
        MessageCli.PRINT_INFO_MOVE.printMessage(playerName, chosenColour, guessedColour);
        break;
      }
    }
    if (round % 3 == 0) {
      Colour powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }
    round++;
  }

  public void showStats() {}
}
