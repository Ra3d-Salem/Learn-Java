import java.util.Scanner;

public class guessTheNumber {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        int secret = (int) (Math.random() * 100) + 1;
        int guess = -5;

        for (int attemps = 1; guess != secret && attemps < 8 ; attemps++) {
            System.out.print("Enter your guess: ");
            guess = inputScanner.nextInt();

            if (guess > 100) {
                System.out.println("Invalid Number.......");
            } else if (guess > secret) {
                System.out.println("Too High");
            } else if (guess < secret) {
                System.out.println("Too Low");
            } else if (guess == secret) {
                System.out.println("Currect!");
                System.out.println("You got it in " + attemps + " attemps");
            }
        }
    }
}