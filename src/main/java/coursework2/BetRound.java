/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

/**
 * It represents the result of a single betting round in the Dice Poker game.
 * It stores the bet amount, dice values, win/loss amount,
 * and the player's bank balance after the round.
 */
public class BetRound {

    // The amount of money bet in this round.
    private final int betAmount;

    // The value of the first die.
    private final int die1;

    // The value of the second die.
    private final int die2;

    // The amount won or lost in this round.
    private final int winLossAmount;

    // The player's bank balance after this round.
    private final int currentBalance;

    /*
     * Constructs a BetRound object to store the bet details, rolled dice, 
     * win/loss outcome, and remaining balance for a single round.
     */
    public BetRound(int betAmount, int die1, int die2,
                    int winLossAmount, int currentBalance) {

        this.betAmount = betAmount;
        this.die1 = die1;
        this.die2 = die2;
        this.winLossAmount = winLossAmount;
        this.currentBalance = currentBalance;
    }

    //Returns the amount won or lost in this round.
    public int getWinLossAmount() {
        return winLossAmount;
    }

 // Returns the current round result with each detail displayed on a separate line.
    public String getSingleRoundResult() {
        String resultText = (winLossAmount >= 0)
                ? "+" + winLossAmount
                : String.valueOf(winLossAmount);

        String outcome = (winLossAmount >= 0)
                ? "WIN"
                : "LOSS";

        return String.format(
                "Dice: [%d, %d]\nBet: £%d\nOutcome: %s\nResult: %s\nCurrent Bank: £%d",
                die1, die2, betAmount, outcome, resultText, currentBalance
        );
    }

    //Returns a formatted summary row for the final game history.
    public String getSummaryRow() {
        String resultText = (winLossAmount >= 0)
                ? "+" + winLossAmount
                : String.valueOf(winLossAmount);

        return String.format(
                "Bet: £%d | Dice: [%d, %d] | Result: %-3s | Bank: £%d",
                betAmount, die1, die2, resultText, currentBalance
        );
    }
}