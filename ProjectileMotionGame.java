// Author:   Nevyle Chinda
// Date:     July 12, 2026
// Program Name: ProjectileMotionGame
// Description: Game that calculates the distance and height of a projectile at different time intervals based on user input for initial velocity and angle of projection.

import java.util.Scanner;

public class ProjectileMotionGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declarations
        double initialVelocity = 0;
        double initialAngle = 0;
        final double GRAVITATION_CONSTANT = 9.81;
        double height = 0;
        double distance = 0;

    }

    /**
     * This takes the velocity and validates if it is within range
     * @return power if within range
     */
    public static double getPower() {
        Scanner input = new Scanner(System.in);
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
    public static double getAngle() {
        Scanner input = new Scanner(System.in);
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
    public static double getImpact() {
        double power = getPower();
        double angle = getAngle();
        double angleInRadians = Math.toRadians(angle);
        // at landing, d_y = 0 and time of flight t = (2 * v * sin(θ)) / g
        double timeOfFlight = (2 * power * Math.sin(angleInRadians)) / GRAVITATION_CONSTANT;
        double distance = power * Math.cos(angleInRadians) * timeOfFlight;
        // Add starting position to get final landing coordinate
    double landingX = startingX + distance;

    return landingX;
    }
}
