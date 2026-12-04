import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessed = false;

        System.out.println("I'm thinking of a number between 1 and 100. You have 7 attempts.");

        while (attempts < maxAttempts && !guessed) {

            System.out.print("Attempt " + (attempts + 1) + ": ");

            if (scanner.hasNextInt()) {

                int guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {

                    System.out.println("Please enter a number between 1 and 100.");

                } else {

                    attempts++;

                    int remainingAttempts = maxAttempts - attempts;
                    String attemptWord = remainingAttempts == 1 ? "attempt" : "attempts";

                    if (guess > secretNumber) {

                        System.out.println("Too high. You have " + remainingAttempts + " " + attemptWord + " left.");

                    } else if (guess < secretNumber) {

                        System.out.println("Too low. You have " + remainingAttempts + " " + attemptWord + " left.");

                    } else {

                        guessed = true;

                        System.out.println("Correct! You guessed it in " + attempts + " attempts.");

                    }


                }

            } else {

                System.out.println("Please enter a valid number.");
                scanner.next();

            }

        }

        if (!guessed) {

            System.out.println("Game over! You have used all your attempts.");
            System.out.println("The correct number was: " + secretNumber);

        }

        scanner.close();

    }
}
