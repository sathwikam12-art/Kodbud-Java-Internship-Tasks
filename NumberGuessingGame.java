import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Generate random number between 1 and 100
        int randomNumber = random.nextInt(100) + 1;

        int userGuess;
        int attempts = 0;

        System.out.println("==================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("==================================");

        System.out.println("I have generated a number between 1 and 100.");
        System.out.println("Try to guess the correct number!");

        do {

            System.out.print("\nEnter your guess (1-100): ");
            userGuess = sc.nextInt();

            // Validate input range
            if(userGuess < 1 || userGuess > 100) {
                System.out.println("Please enter a number between 1 and 100 only.");
                continue;
            }

            attempts++;

            // Compare guessed number
            if(userGuess < randomNumber) {
                System.out.println("Too Low! Try a bigger number.");
            }

            else if(userGuess > randomNumber) {
                System.out.println("Too High! Try a smaller number.");
            }

            else {
                System.out.println("\nCorrect! You guessed the number.");
                System.out.println("The number was: " + randomNumber);
                System.out.println("Total Attempts: " + attempts);
            }

        } while(userGuess != randomNumber);

        System.out.println("\nThank you for playing!");

        sc.close();
    }
}