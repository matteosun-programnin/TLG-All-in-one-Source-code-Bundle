//Java Presents

//The Letter Gamble (Java edition)
//Digital Slot machine

import java.util.Random;
import java.util.Scanner;

public class thelettergambleJavaedition {
    private static final char[] LETTERS = {'A', 'B', 'C', 'D', 'E'};

    public static char[] spinRow(Random rng) {
        return new char[] {
            LETTERS[rng.nextInt(LETTERS.length)],
            LETTERS[rng.nextInt(LETTERS.length)],
            LETTERS[rng.nextInt(LETTERS.length)]
        };
    }

    public static void printRow(char[] row) {
        System.out.println("---------");
        System.out.println(row[0] + " | " + row[1] + " | " + row[2]);
        System.out.println("---------");
    }

    public static int getPayout(char[] row, int bet) {
        if (row[0] == row[1] && row[1] == row[2]) {
            if (row[0] == 'A') {
                return bet * 3;
            } else if (row[0] == 'B') {
                return bet * 4;
            } else if (row[0] == 'C') {
                return bet * 5;
            } else if (row[0] == 'D') {
                return bet * 10;
            } else if (row[0] == 'E') {
                return bet * 20;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int balance = 100;
        Random rng = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("-The Letter Gamble-");
        System.out.println("-------------------");
        System.out.println("Letters: A B C D E ");
        System.out.println("-------------------");

        while (balance > 0) {
            System.out.println("Current Balance: $" + balance);
            System.out.print("Place your bets here: ");

            String input = scanner.nextLine().trim();
            int bet;

            if (!input.matches("\\d+")) {
                System.out.println("wrong bet dude, i said the VALID bet");
                continue;
            }

            try {
                bet = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("wrong bet dude, i said the VALID bet");
                continue;
            }

            if (bet > balance) {
                System.out.println("Insufficient Funds");
                continue;
            }

            if (bet <= 0) {
                System.out.println("bet must be GREATER than 0");
                continue;
            }

            balance -= bet;

            char[] row = spinRow(rng);
            System.out.println("Spinning...\n");
            printRow(row);

            int payout = getPayout(row, bet);

            if (payout > 0) {
                System.out.println("You won $" + payout + ", so GG moment");
            } else {
                System.out.println("Sorry, you've lost this round");
            }

            balance += payout;

            if (balance <= 0) {
                break;
            }

            System.out.print("Do you want to spin again? (Y/N): ");
            String againInput = scanner.nextLine().trim().toUpperCase();
            char playAgain = againInput.isEmpty() ? '\0' : againInput.charAt(0);

            if (playAgain != 'N') {
                continue;
            }

            if (playAgain != 'Y') {
                break;
            }
        }

        System.out.println("Game's over, Your final balance is $" + balance + " and try it again");
        scanner.close();
    }
}

//NOTE - please do not mess or clean this code up because if you do that, this will not work