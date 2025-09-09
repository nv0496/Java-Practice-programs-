import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object for user input.

        System.out.print("Enter an integer: "); // Prompt the user to enter an integer.
        int number = input.nextInt(); // Read the integer from the user.

        int sum = 0; // Initialize the sum of divisors to 0.

        // Loop through all numbers from 1 to number - 1.
        for (int i = 1; i < number; i++) {
            if (number % i == 0) { // Check if i is a divisor of number.
                sum += i; // Add i to the sum if it's a divisor.
            }
        }

        // Check if the sum of divisors is greater than the number.
        if (sum > number) {
            System.out.println(number + " is an Abundant Number.");
        } else {
            System.out.println(number + " is not an Abundant Number.");
        }
        input.close(); //close the scanner
    }
}