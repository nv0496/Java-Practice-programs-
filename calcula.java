import java.util.Scanner;
class calcula{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        double num1,num2; // Declare double variables to store the two numbers.
        int choice; // Declare an integer variable to store the user's choice.
        System.out.println("Enter the first number and the second number:"); // Prompt the user to enter two numbers.
        num1=input.nextDouble(); // Read the first number from the user.
        num2=input.nextDouble(); // Read the second number from the user.
        System.out.println("The menu is\n1.Addition\n2.Subtraction\n3.Mutliplication\n4.Divison\n5.Exit"); // Display the menu options.
        System.out.println("Enter the choice:"); // Prompt the user to enter their choice.
        choice=input.nextInt(); // Read the user's choice.
        switch(choice){ // Start a switch statement based on the user's choice.
            case 1: // If the choice is 1 (Addition).
                System.out.println("The sum of "+num1+" and "+num2+" is "+(num1+num2)+" "); // Print the sum of the two numbers.
                break; // Exit the switch statement.
            case 2: // If the choice is 2 (Subtraction).
                System.out.println("The difference of "+num1+" and "+num2+" is "+(num1-num2)+" "); // Print the difference of the two numbers.
                break; // Exit the switch statement.
            case 3: // If the choice is 3 (Multiplication).
                System.out.println("The product of "+num1+" and "+num2+" is "+(num1*num2)+" "); // Print the product of the two numbers.
                break; // Exit the switch statement.
            case 4: // If the choice is 4 (Division).
                System.out.println("The quotient of "+num1+" and "+num2+" is "+(num1/num2)+" "); // Print the quotient of the two numbers.
                break; // Exit the switch statement.
            case 5: // If the choice is 5 (Exit).
                System.out.println("--------EXIT-------"); // Print an exit message.
                break; // Exit the switch statement.
            default: // If the choice is not any of the above.
                System.out.println("Encountered Error"); // Print an error message.
                break; // Exit the switch statement.
        }
    }
}