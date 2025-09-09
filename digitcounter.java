import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object for user input.

        System.out.print("Enter an integer: "); // Prompt the user to enter an integer.
        int number = input.nextInt(); // Read the integer from the user.

        int count = 0; // Initialize a counter variable to 0.
        int tempNumber = number; // Create a temporary variable to avoid modifying the original number.

        if (tempNumber == 0) { // Handle the case where the input is 0.
            count = 1; // 0 has one digit.
        } else {
            while (tempNumber != 0) { // Loop until the number becomes 0.
                tempNumber /= 10; // Remove the last digit by integer division.
                count++; // Increment the counter for each digit.
            }
        }

        System.out.println("The number of digits in " + number + " is: " + count); // Display the result.
        input.close(); // close the scanner
    }
}