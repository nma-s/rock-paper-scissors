import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //  Declare variables
        int numOfRounds = 0;
        int userInput;
        int computerInput;
        int round = 1;
        int userWin = 0;
        int tie = 0;
        int computerWin= 0;

        //  Initialize Scanner

        boolean isValid = false;

        Scanner scanner = new Scanner(System.in);
        System.out.println("How how many rounds do you want to play?");

        try {
            numOfRounds = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: please enter a valid integer for number of rounds.");
        }

        if (numOfRounds < 1 || numOfRounds > 10) {
            System.out.println("Error: The number of rounds must be between 1 and 10");
        }

        while(round <= numOfRounds){
            System.out.println();
            System.out.println("Round " + round + " out of " + numOfRounds);
            System.out.println("Please choose 1 = Rock, 2 = Paper, 3 = Scissors");
            userInput = Integer.parseInt(scanner.nextLine());

            Random randomGenerator = new Random();
            computerInput = randomGenerator.nextInt(3) + 1;

            System.out.println();
            System.out.println("User chose: " + convertChoiceToString(userInput));
            System.out.println("Computer chose: " + convertChoiceToString(computerInput));

            if (computerInput == userInput){
                tie++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("Tie! Both choices are the same");
            } else if (computerInput == 1 && userInput == 3){
                computerWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("Computer wins this rounds!");
            } else if (computerInput == 1 && userInput == 2) {
                userWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("User wins this round");
            } else if (computerInput == 2 && userInput == 1) {
                computerWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("Computer wins this rounds!");
            } else if (computerInput == 2 && userInput == 3) {
                userWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("User wins this round");
            } else if (computerInput == 3 && userInput == 1) {
                userWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("User wins this round");
            } else if (computerInput == 3 && userInput == 2) {
                computerWin++;
                System.out.println();
                System.out.println("***RESULTS***");
                System.out.println("Computer wins this rounds!");
            }

            round++;
        }

        System.out.println();
        System.out.println("**** SCOREBOARD *****");
        System.out.println("Ties: " + tie );
        System.out.println("Computer Wins: " + computerWin);
        System.out.println("User Wins: " + userWin);

        if (computerWin > userWin) {
            System.out.println("Final Winner is the Computer");
        } else if (computerWin < userWin) {
            System.out.println("Final Winner is the User");
        } else System.out.println("No winners! It's a tie");
        scanner.close();
    }
    private static String convertChoiceToString(int number){

        return switch (number) {
            case 1 -> "Rock";
            case 2 -> "Paper";
            case 3 -> "Scissors";
            default -> "Unknown";
        };
    }
}