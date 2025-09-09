import java.util.Scanner; // Import the Scanner class for user input

class nums {
    public static void main(String[] args) {
        double num1, num2, sum, prod, diff, div; // Declare variables to store numbers and results

        Scanner input = new Scanner(System.in); // Create a Scanner object to read input from the console

        System.out.println("Enter the first number:"); // Prompt the user to enter the first number
        num1 = input.nextDouble(); // Read the first number as a double

        System.out.println("Enter the second number:"); // Prompt the user to enter the second number
        num2 = input.nextDouble(); // Read the second number as a double

        sum = num1 + num2; // Calculate the sum of the two numbers
        prod = num1 * num2; // Calculate the product of the two numbers
        diff = num1 - num2; // Calculate the difference of the two numbers
        div = num1 / num2; // Calculate the division of the two numbers

        System.out.println("The product of " + num1 + " and " + num2 + " is " + prod + " "); // Print the product
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum + " "); // Print the sum
        System.out.println("The difference of " + num1 + " and " + num2 + " is " + diff + " "); // Print the difference
        System.out.println("The division of " + num1 + " and " + num2 + " is " + div + " ");}} // Print the division