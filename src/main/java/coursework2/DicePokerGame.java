/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

/**
 * Controls the main Dice Poker game logic.
 * This class manages the player's balance, rounds, dice rolling,
 * betting results, and game history.
 */
public class DicePokerGame {

    // Starting money given to each player.
    private static final int STARTING_BALANCE = 6;

    // Maximum number of rounds allowed in a game.
    private static final int MAX_ROUNDS = 5;

    // Player name.
    private final String playerName;

    // Current amount of money in the player's bank.
    private int bankBalance;

    // Number of rounds remaining.
    private int roundsLeft;

    // Stores the result of each betting round.
    private final BetRound[] history;

    // Number of rounds already completed.
    private int betCount;

    // First dice object.
    private final Die die1;

    // Second dice object.
    private final Die die2;


    /**
     * Initializes a new Dice Poker game with default player settings, 
     * initial balance (£6), and game state objects.
     */
    public DicePokerGame(String playerName) {

        this.playerName = (playerName == null || playerName.trim().isEmpty())
                ? "Player 1"
                : playerName.trim();

        this.bankBalance = STARTING_BALANCE;
        this.roundsLeft = MAX_ROUNDS;
        this.betCount = 0;

        this.history = new BetRound[MAX_ROUNDS];

        this.die1 = new Die();
        this.die2 = new Die();
    }


    // Checks if the player has remaining funds and rounds left to continue playing.
    public boolean canPlay() {
        return bankBalance > 0 && roundsLeft > 0;
    }


    /**
     * Executes one round of play by rolling dice, calculating payouts/losses, 
     * updating bank balance, and storing the round in history.
     */
    public void playRound(int betAmount) {

        die1.roll();
        die2.roll();

        int firstDieValue = die1.getValue();
        int secondDieValue = die2.getValue();

        int winLossAmount;

        // Doubles: player wins triple the bet
        if (firstDieValue == secondDieValue) {
            winLossAmount = betAmount * 3;
        }

        // Sequential numbers: player wins double the bet
        else if (Math.abs(firstDieValue - secondDieValue) == 1) {
            winLossAmount = betAmount * 2;
        }

        // Other combinations: player loses the bet
        else {
            winLossAmount = -betAmount;
        }


        bankBalance += winLossAmount;
        roundsLeft--;

        history[betCount] = new BetRound(
                betAmount,
                firstDieValue,
                secondDieValue,
                winLossAmount,
                bankBalance
        );

        betCount++;
    }


    // Returns the most recent round result, or null if no rounds have been played.
    public BetRound getLastRound() {

        if (betCount > 0) {
            return history[betCount - 1];
        }

        return null;
    }




    // Creates a formatted game history summary of all completed rounds.
    public String getFormattedHistory() {

        if (betCount == 0) {
            return "No rounds played yet.";
        }


        StringBuilder summary = new StringBuilder();

        for (int i = 0; i < betCount; i++) {

            summary.append("Round ")
                   .append(i + 1)
                   .append(": ")
                   .append(history[i].getSummaryRow())
                   .append("\n");
        }

        return summary.toString();
    }


    // Returns player name.
    public String getPlayerName() {
        return playerName;
    }


    // Returns current bank balance.
    public int getBankBalance() {
        return bankBalance;
    }


    // Returns remaining rounds.
    public int getRoundsLeft() {
        return roundsLeft;
    }


    // Returns game history as an array of BetRound objects.
    public BetRound[] getHistory() {
        return history;
    }


    // Returns number of completed bets.
    public int getBetCount() {
        return betCount;
    }
}