package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int round;
  private int numRounds;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    this.round = 1;
    this.numRounds = numRounds;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(round, numRounds);
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();
    round++;
  }

  public void showStats() {}
}
