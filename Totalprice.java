import java.util.Scanner; // Import the Scanner class for user input

class price {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object to read user input
        double unitprice, total; // Declare double variables for unit price and total
        int quantity; // Declare an integer variable for quantity

        System.out.println("Enter the quantity of the items that you want to purchase:"); // Prompt the user to enter the quantity
        quantity = input.nextInt(); // Read the quantity from the user

        System.out.println("Enter the price of the item that you want to purchase:"); // Prompt the user to enter the unit price
        unitprice = input.nextDouble(); // Read the unit price from the user

        total = unitprice * quantity; // Calculate the total price

        System.out.println("The total purchase price is INR" + total + "if the quantity is " + quantity + " and unit price is INR" + unitprice + " "); // Print the total purchase price, quantity, and unit price
        input.close(); // Close the Scanner to release resources
    }
}