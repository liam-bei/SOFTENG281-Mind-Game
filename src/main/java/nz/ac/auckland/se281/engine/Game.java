package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.ai.Ai;
import nz.ac.auckland.se281.ai.AiFactory;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private String playerName;
  private int round;
  private int numRounds;
  private Ai ai;
  private Colour[] playerColours;
  private Colour[] aiColours;
  private Colour powerColour;
  private Colour[] playerMoves;
  private Colour lastMove;
  private boolean wonLastRound;
  private boolean activeGame;
  private int playerPoints;
  private int aiPoints;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // get player name and print welcome message
    this.playerName = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(playerName);
    // game initialisation and setup
    this.round = 1;
    this.numRounds = numRounds;
    this.ai = AiFactory.createAi(difficulty);
    this.playerColours = new Colour[2];
    this.aiColours = new Colour[2];
    this.powerColour = null;
    this.playerMoves = new Colour[numRounds];
    this.lastMove = null;
    wonLastRound = false;
    this.activeGame = true;
    this.playerPoints = 0;
    this.aiPoints = 0;
  }

  public void play() {
    // check to ensure there is an active game
    if (!activeGame) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    MessageCli.START_ROUND.printMessage(round, numRounds);

    // Human player input
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    while (true) {
      // get input
      String input = Utils.scanner.nextLine();
      String[] inputs = input.strip().split(" ");
      // check correct number of inputs
      if (inputs.length != 2) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }
      playerColours[0] = Colour.fromInput(inputs[0]);
      playerColours[1] = Colour.fromInput(inputs[1]);
      // check valid inputs
      if (playerColours[0] == null || playerColours[1] == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      } else {
        // if inputs correct, print message and break
        MessageCli.PRINT_INFO_MOVE.printMessage(playerName, playerColours[0], playerColours[1]);
        break;
      }
    }

    // check if AI needs to change its strategy
    ai.checkStrategyUpdate(round, wonLastRound);

    // AI player input
    aiColours = this.ai.chooseColours(playerMoves, lastMove);
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiColours[0], aiColours[1]);

    // pick power colour every 3 rounds
    if (round % 3 == 0) {
      this.powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }

    // Get round outcome
    if (playerColours[1] == aiColours[0]) { // player points
      if (round % 3 == 0 && playerColours[1] == powerColour) {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(playerName, 3);
        playerPoints += 3;
      } else {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(playerName, 1);
        playerPoints++;
      }
    } else {
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(playerName, 0);
    }
    if (aiColours[1] == playerColours[0]) { // AI points
      wonLastRound = true;
      if (round % 3 == 0 && aiColours[1] == powerColour) {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 3);
        aiPoints += 3;
      } else {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 1);
        aiPoints++;
      }
    } else {
      wonLastRound = false;
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 0);
    }

    // update player move history
    this.playerMoves[round - 1] = playerColours[0];
    this.lastMove = playerColours[0];
    // check if game is over
    if (round == numRounds) {
      // print final stats and winner
      showStats();
      MessageCli.PRINT_END_GAME.printMessage();
      if (playerPoints > aiPoints) {
        MessageCli.PRINT_WINNER_GAME.printMessage(playerName);
      } else if (aiPoints > playerPoints) {
        MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME);
      } else {
        MessageCli.PRINT_TIE_GAME.printMessage();
      }
      this.activeGame = false;
    } else {
      // if game not over, increment round
      round++;
    }
  }

  public void showStats() {
    // check to ensure there is an active game
    if (!activeGame) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }
    // print player and AI points
    MessageCli.PRINT_PLAYER_POINTS.printMessage(playerName, playerPoints);
    MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiPoints);
  }
}
