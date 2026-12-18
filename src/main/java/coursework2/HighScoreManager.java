/**
 * Matriculation Number: 40840491
 * Name: Phyu Sin Theint
 * Module: SET09802 Software Development 1
 * Project: Dice Poker Game
 */

package coursework2;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages the high score table for the Dice Poker game.
 * This class stores player scores, sorts them by highest score,
 * and saves/loads data from a text file.
 */
public class HighScoreManager {

    // File used to store high score records.
    private static final String FILE_NAME = "highscores.txt";

    // List containing all player score records.
    private final List<ScoreRecord> scores;


    // Creates a HighScoreManager and loads existing scores from the file.
    public HighScoreManager() {

        scores = new ArrayList<>();
        loadScores();
    }


    /**
     * Adds a new player score to the list, sorts all records in 
     * descending order, and saves the updated leaderboard to file.
     */
    public void addScore(String name, int score) {

        scores.add(new ScoreRecord(name, score));
        Collections.sort(scores);
        saveScores();
    }


    /**
     * Generates a formatted String table displaying the top 10 high scores,
     * or a message if no records exist.
     */
    public String getFormattedHighScores() {

        if (scores.isEmpty()) {
            return "No high scores recorded yet.";
        }

        StringBuilder table = new StringBuilder();

        table.append("HIGH SCORES (TOP 10)\n\n");

        int limit = Math.min(10, scores.size());

        for (int i = 0; i < limit; i++) {

            ScoreRecord record = scores.get(i);

            table.append(String.format(
                    "%d. %s: £%d\n",
                    i + 1,
                    record.getName(),
                    record.getScore()
            ));
        }

        return table.toString();
    }


    /**
     * Loads saved high scores from the text file.
     * Each line contains player name and score separated by a comma.
     */
    private void loadScores() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }


        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 2) {

                    String name = data[0].trim();
                    int score = Integer.parseInt(data[1].trim());

                    scores.add(new ScoreRecord(name, score));
                }
            }


            Collections.sort(scores);


        } catch (IOException | NumberFormatException e) {

            System.err.println("Unable to load high scores: " + e.getMessage());
        }
    }


    // Saves all high scores to the text file.
    private void saveScores() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (ScoreRecord record : scores) {

                writer.println(
                        record.getName() + "," + record.getScore()
                );
            }


        } catch (IOException e) {

            System.err.println("Unable to save high scores: " + e.getMessage());
        }
    }
}