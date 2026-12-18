# Dice Poker Game (Java Swing)

Object-oriented desktop Dice Poker game built with Java, Java Swing, and Maven.

## Features
- Modular OOP architecture with encapsulated game state and betting rounds
- Variable betting (£1–£4) and automated poker hand evaluation
- Persistent high-score tracking (`highscores.txt`)
- Interactive Java Swing graphical user interface

## Prerequisites
- Java Development Kit (JDK 25, matching `pom.xml`)
- Maven (or an IDE with built-in Maven support such as IntelliJ IDEA)

## Project Structure
- `src/main/java/dicepoker/Main.java` — Application entry point and GUI setup
- `src/main/java/dicepoker/DicePokerGame.java` — Core game logic and hand evaluation
- `src/main/java/dicepoker/BetRound.java` — Betting round flow and validation
- `src/main/java/dicepoker/Die.java` — Die model and rolling behavior
- `src/main/java/dicepoker/HighScoreManager.java` — High-score file persistence
- `src/main/java/dicepoker/ScoreRecord.java` — Score entry data model
- `highscores.txt` — Saved high-score records
- `pom.xml` — Maven project configuration

## How to Run
1. Clone or download this repository.
2. Open the folder in IntelliJ IDEA (or another Java IDE) as a Maven project.
3. Run `src/main/java/dicepoker/Main.java`.
