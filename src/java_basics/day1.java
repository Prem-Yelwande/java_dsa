package java_basics;
import java.util.Scanner;

/**
 * Day 1: Basic input and circle calculations.
 * Demonstrates Scanner usage, Math.PI, and basic validation.
 * Always close the Scanner to free system resources.
 * Assumes radius units are consistent (e.g. cm or m).
 */
public class day1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // needed for user input

        System.out.print("Enter the radius: ");
        double radius;
        try {
            radius = sc.nextDouble();
        } catch (Exception e) {
            System.out.println("Error: Please enter a valid numeric radius.");
            sc.close();
            return;
        }

        // Basic validation: radius should be positive
        if (radius <= 0) {
            System.out.println("Error: Radius must be a positive number greater than zero.");
            sc.close();
            return;
        }

        // Circumference = 2 * π * r ; Area = π * r²
        // Units of the result match the units of the radius input.
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.printf("Circumference: %.2f%n", circumference);
        System.out.printf("Area: %.2f%n", area);

        sc.close();
    }
}
