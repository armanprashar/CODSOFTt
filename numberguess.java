import java.util.Random;
import java.util.Scanner;

public class numberguess {

 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Random random = new Random();

    int totalScore = 0;
    int roundsPlayed = 0;
    String playAgain;
     do {
        int secretNumber = random.nextInt(100) + 1;
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessedCorrectly = false;
        roundsPlayed++;
        System.out.println("\nWelcome to Number Guessing Game");
        System.out.println("Guess the number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts");
         while (attempts < maxAttempts) {
         System.out.print("Enter your guess: ");
         int guess = sc.nextInt();
         attempts++;
         if (guess == secretNumber) {
          System.out.println("Correct Guess");
          System.out.println("You guessed in " + attempts + " attempts");
           int roundScore = (maxAttempts - attempts + 1) * 10;
            totalScore += roundScore;
             System.out.println("Score: " + roundScore);
             guessedCorrectly = true;
             break;
                } else if (guess < secretNumber) {
                    System.out.println("Number is too low");
                } else {

                    System.out.println("Number is too high");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {

                System.out.println("Game Over");
                System.out.println("Correct number was: " + secretNumber);
            }

            System.out.println("\nTotal Score: " + totalScore);
            System.out.println("Rounds Played: " + roundsPlayed);

            System.out.print("\nPlay again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing");
        sc.close();
    }
}