import java.util.Scanner; // Import the Scanner class for user input

class div {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object to read user input
        double number1, number2, quot, rem; // Declare double variables for the numbers, quotient, and remainder

        System.out.println("Enter the 1st number:"); // Prompt the user to enter the first number
        number1 = input.nextDouble(); // Read the first number from the user

        System.out.println("Enter the 2nd number:"); // Prompt the user to enter the second number
        number2 = input.nextDouble(); // Read the second number from the user

        quot = number1 / number2; // Calculate the quotient of the division
        rem = number1 % number2; // Calculate the remainder of the division

        System.out.println("The quotient of the division of " + number1 + " and " + number2 + " is " + quot + " and the remainder is " + rem + " "); // Print the quotient and remainder
        input.close(); // Close the Scanner to release resources
    }
}