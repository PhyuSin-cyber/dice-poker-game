/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

import java.util.Random;

/**
 * It represents a standard six-sided die.
 * The die can be rolled to generate a random value between 1 and 6.
 */
public class Die {

    // Number of sides on the die.
    private static final int SIDES = 6;

    // Minimum value that can be rolled.
    private static final int MIN_VALUE = 1;

    // Current value of the die.
    private int value;

    // Random number generator used for rolling the die.
    private final Random random;

    //Creates a new Die object and rolls it once to generate its initial value.
    public Die() {
        random = new Random();
        roll();
    }

     // Rolls the die and generates a random value between 1 and 6.
    public void roll() {
        value = random.nextInt(SIDES) + MIN_VALUE;
    }

    // Returns the current value of the die.
    public int getValue() {
        return value;
    }
}