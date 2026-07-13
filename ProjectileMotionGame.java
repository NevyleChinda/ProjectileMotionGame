// Author:   Nevyle Chinda
// Date:     July 12, 2026
// Program Name: ProjectileMotionGame
// Description: Game that calculates the distance and height of a projectile at different time intervals based on user input for initial velocity and angle of projection.

import java.util.Scanner;

public class ProjectileMotionGame {

    static final double GRAVITATION_CONSTANT = 9.81;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Player 1's name: ");
        String player1Name = input.next();
        System.out.print("Enter Player 2's name: ");
        String player2Name = input.next();

        int player1Score = 0;
        int player2Score = 0;
        boolean playAgain = true;

        while (playAgain) {
            int winner = runGame(input, player1Name, player2Name);
            if (winner == 1) {
                player1Score++;
            } else {
                player2Score++;
            }

            System.out.println("\nScore: " + player1Name + " = " + player1Score
                + ", " + player2Name + " = " + player2Score);

            System.out.print("\nPlay again? (yes/no): ");
            String response = input.next();
            playAgain = response.equalsIgnoreCase("yes");
        }

        System.out.println("Thanks for playing!");
        input.close();
    }

    /**
     * This takes the velocity and validates if it is within range
     * @return power if within range
     */
    public static double getPower(Scanner input) {
        double power = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter the power (m/s) [1-1000]: ");
            if (input.hasNextDouble()) {
                power = input.nextDouble();
                if (power >= 1 && power <= 1000) {
                    validInput = true;
                } else {
                    System.out.println("Invalid input. Please enter a value between 1 and 1000.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.next(); // Clear the invalid input
            }
        }
        return power;
    }

    /**
     * This takes the angle and validates if it is within range
     * @return angle if within range
     */
    public static double getAngle(Scanner input) {
        double angle = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter the angle (degrees) [0-180]: ");
            if (input.hasNextDouble()) {
                angle = input.nextDouble();
                if (angle >= 0 && angle <= 180) {
                    validInput = true;
                } else {
                    System.out.println("Invalid input. Please enter a value between 0 and 180.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.next(); // Clear the invalid input
            }
        }
        return angle;
    }

    /**
     * This uses the first 2 methods to determine and @return the x coordinate where the shot lands
     */
    public static double getImpact(Scanner input, double startingX) {
        double power = getPower(input);
        double angle = getAngle(input);
        double angleInRadians = Math.toRadians(angle);
        // at landing, d_y = 0 and time of flight t = (2 * v * sin(θ)) / g
        double timeOfFlight = (2 * power * Math.sin(angleInRadians)) / GRAVITATION_CONSTANT;
        double distance = Math.round(power * Math.cos(angleInRadians) * timeOfFlight);
        // Add starting position to get final landing coordinate
        double landingX = startingX + distance;

        return landingX;
    }

    /**
     * 2 players, alternating shots checking and @returns the player number who wins
     */
    public static int runGame(Scanner input, String player1Name, String player2Name) {
        double player1X = Math.round(Math.random() * 400);
        double player2X = Math.round(Math.random() * 400);

        System.out.println(player1Name + " is at position " + player1X + "m");
        System.out.println(player2Name + " is at position " + player2X + "m");

        while (true) {
            System.out.println("\n" + player1Name + "'s turn:");
            double shot1 = getImpact(input, player1X);
            System.out.println(player1Name + "'s shot landed at x = " + shot1 + "m");

            if (Math.abs(shot1 - player2X) < 1) {
                System.out.println(player1Name + " wins!");
                return 1;
            }

            System.out.println("\n" + player2Name + "'s turn:");
            double shot2 = getImpact(input, player2X);
            System.out.println(player2Name + "'s shot landed at x = " + shot2 + "m");

            if (Math.abs(shot2 - player1X) < 1) {
                System.out.println(player2Name + " wins!");
                return 2;
            }
        }
    }
}