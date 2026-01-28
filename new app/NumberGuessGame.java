import java.util.*;
import java.io.*;

public class NumberGuessGame {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    static final String FILE_NAME = "highscore.txt";

    public static void main(String[] args) {

        System.out.println("🎯 Welcome to the Number Guessing Game!");

        boolean playAgain;

        do {
            int maxNumber = 100;
            int maxAttempts = 7;

            // Difficulty Selection
            System.out.println("\nChoose Difficulty Level:");
            System.out.println("1. Easy (1 - 50, 10 attempts)");
            System.out.println("2. Medium (1 - 100, 7 attempts)");
            System.out.println("3. Hard (1 - 200, 5 attempts)");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    maxNumber = 50;
                    maxAttempts = 10;
                    break;
                case 2:
                    maxNumber = 100;
                    maxAttempts = 7;
                    break;
                case 3:
                    maxNumber = 200;
                    maxAttempts = 5;
                    break;
                default:
                    System.out.println("Invalid choice! Defaulting to Medium.");
            }

            int numberToGuess = random.nextInt(maxNumber) + 1;
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and " + maxNumber);

            while (attemptsUsed < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attemptsUsed++;

                if (guess > numberToGuess) {
                    System.out.println("Too high 📈");
                } else if (guess < numberToGuess) {
                    System.out.println("Too low 📉");
                } else {
                    System.out.println("🎉 Correct! You guessed the number!");
                    guessedCorrectly = true;
                    break;
                }

                System.out.println("Attempts left: " + (maxAttempts - attemptsUsed));
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts!");
                System.out.println("The number was: " + numberToGuess);
            } else {
                checkHighScore(attemptsUsed);
            }

            // Play Again Option
            System.out.print("\nDo you want to play again? (yes/no): ");
            sc.nextLine(); // consume newline
            String again = sc.nextLine();
            playAgain = again.equalsIgnoreCase("yes");

        } while (playAgain);

        System.out.println("\n👋 Thanks for playing!");
        sc.close();
    }

    // File Handling for High Score
    static void checkHighScore(int attempts) {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                FileWriter fw = new FileWriter(file);
                fw.write(String.valueOf(attempts));
                fw.close();
                System.out.println("🏆 New High Score: " + attempts + " attempts!");
                return;
            }

            Scanner fileScanner = new Scanner(file);
            int bestScore = Integer.parseInt(fileScanner.nextLine());
            fileScanner.close();

            if (attempts < bestScore) {
                FileWriter fw = new FileWriter(file);
                fw.write(String.valueOf(attempts));
                fw.close();
                System.out.println("🏆 New High Score! Attempts: " + attempts);
            } else {
                System.out.println("⭐ Best Score so far: " + bestScore + " attempts");
            }

        } catch (Exception e) {
            System.out.println("Error handling high score file.");
        }
    }
}
