/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

import javax.swing.JOptionPane;

/**
 * Main class that controls the Dice Poker application.
 * Handles user interaction through JOptionPane dialogs
 * and manages the game flow.
 */
public class Main {

    // Main method that initializes and controls the Dice Poker game execution.
    public static void main(String[] args) {

        HighScoreManager highScoreManager = new HighScoreManager();

        String playerName = getValidPlayerName();

        if (playerName == null) {
            showGoodbyeMessage();
            return;
        }

        boolean playAgain = true;

        while (playAgain) {

            DicePokerGame game = new DicePokerGame(playerName);

            showGameStartMessage(game);

            while (game.canPlay()) {

                int betAmount = getValidBet(game);

                // Player chose to exit the game.
                if (betAmount == -1) {
                    break;
                    
                }

                game.playRound(betAmount);

                showRoundResult(game);
            }

            // Only completed games are added to the high score table.
            if (game.getRoundsLeft() == 0 || game.getBankBalance() <= 0) {

                highScoreManager.addScore(
                        game.getPlayerName(),
                        game.getBankBalance()
                );

                showFinalSummary(game, highScoreManager);

                playAgain = askPlayAgain(game.getPlayerName());

            } else {
                playAgain = false;
            }
        }

        showGoodbyeMessage();
    }


    // Prompts the user to enter a valid player name using input dialogs.
    private static String getValidPlayerName() {

        while (true) {

            String input = JOptionPane.showInputDialog(
                    null,
                    "Welcome to Dice Poker Game!\nPlease enter your name:",
                    "Player Setup",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (input == null) {
                return null;
            }

            if (!input.trim().isEmpty()) {
                return input.trim();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Please enter a valid name to start the game!",
                    "Name Required",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }


    // Displays a welcome message and initial game rules to the player.
    private static void showGameStartMessage(DicePokerGame game) {

        JOptionPane.showMessageDialog(
                null,
                "Welcome, " + game.getPlayerName()
                        + "!\nYou start with £6."
                        + "\nYou have a maximum of 5 rounds.",
                "Game Start",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    // // Prompts for a bet, validates the amount, and handles exit confirmation.
    private static int getValidBet(DicePokerGame game) {

        while (true) {

            String input = JOptionPane.showInputDialog(
                    null,
                    "Player: " + game.getPlayerName()
                            + "\nCurrent Bank: £" + game.getBankBalance()
                            + "\nRounds Left: " + game.getRoundsLeft()
                            + "\n\nEnter your bet amount (£1 - £4):",
                    "Place Bet",
                    JOptionPane.QUESTION_MESSAGE
            );

            // Player clicked Cancel.
            if (input == null) {

                int option = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to exit the game?",
                        "Exit Game",
                        JOptionPane.YES_NO_OPTION
                );

                if (option == JOptionPane.YES_OPTION) {
                    return -1;
                }

                continue;
            }

            // Player left the input empty.
            if (input.trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please enter a bet amount.",
                        "Input Required",
                        JOptionPane.WARNING_MESSAGE
                );

                continue;
            }

            try {

                int betAmount = Integer.parseInt(input.trim());

                if (betAmount < 1 || betAmount > 4) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid bet amount!\n"
                                    + "Please enter between £1 and £4.",
                            "Invalid Bet",
                            JOptionPane.ERROR_MESSAGE
                    );

                } else if (betAmount > game.getBankBalance()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Insufficient funds!\nYour current balance is £"
                                    + game.getBankBalance(),
                            "Invalid Bet",
                            JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    return betAmount;
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please enter a valid number.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // Displays the outcome of the most recently played round.
    private static void showRoundResult(DicePokerGame game) {

        BetRound latestRound = game.getLastRound();

        String message =
                "Round " + game.getBetCount()
                + " Result\n\n"
                + latestRound.getSingleRoundResult()
                + "\n\nRemaining Rounds: "
                + game.getRoundsLeft();

        JOptionPane.showMessageDialog(
                null,
                message,
                "Round Outcome",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    // Displays the final game history and top high scores leaderboard.
    private static void showFinalSummary(
            DicePokerGame game,
            HighScoreManager highScoreManager) {

        String endReason;

        if (game.getBankBalance() <= 0) {

            endReason = "Game Over: You ran out of money!";

        } else {

            endReason = "Game Over: You completed all 5 rounds!";
        }

        StringBuilder summary = new StringBuilder();

        summary.append(endReason)
               .append("\n\nPlayer: ")
               .append(game.getPlayerName())
               .append("\n\nFINAL GAME HISTORY\n")
               .append(game.getFormattedHistory())
               .append("\nFinal Remaining Balance: £")
               .append(game.getBankBalance());

        JOptionPane.showMessageDialog(
                null,
                summary.toString(),
                "Final Game Results",
                JOptionPane.INFORMATION_MESSAGE
        );

        JOptionPane.showMessageDialog(
                null,
                highScoreManager.getFormattedHighScores(),
                "High Scores Leaderboard",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    // Asks the player if they would like to play another game session.
    private static boolean askPlayAgain(String playerName) {

        int option = JOptionPane.showConfirmDialog(
                null,
                "Do you want to play another game, "
                        + playerName + "?",
                "Play Again",
                JOptionPane.YES_NO_OPTION
        );

        return option == JOptionPane.YES_OPTION;
    }


    // Displays goodbye message.
    private static void showGoodbyeMessage() {

        JOptionPane.showMessageDialog(
                null,
                "Thank you for playing Dice Poker!",
                "Dice Poker",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}