/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

/**
 * Represents a player's score record in the high score table.
 * Each record stores the player's name and remaining bank balance.
 * Records are compared based on score, with higher scores ranked first.
 */
public class ScoreRecord implements Comparable<ScoreRecord> {

    // Name of the player.
    private final String name;

    // Player's final remaining balance.
    private final int score;


    // Creates a new score record with the player's name and final score.
    public ScoreRecord(String name, int score) {

        this.name = name;
        this.score = score;
    }


    // Returns the player's name.
    public String getName() {
        return name;
    }


    // Returns the player's score.
    public int getScore() {
        return score;
    }


    /**
     * Compares two score records so that higher scores are placed 
     * before lower scores in the high score table (descending order).
     */
    @Override
    public int compareTo(ScoreRecord other) {

        return Integer.compare(other.score, this.score);
    }
}