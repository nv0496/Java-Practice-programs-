import java.util.Scanner;
class countd{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        int number; // Declare an integer variable to store the user's input.
        System.out.println("Enter the number:"); // Prompt the user to enter a number.
        number=input.nextInt(); // Read the integer input from the user and store it in the 'number' variable.
        System.out.println(" "+number+" "); // Print the initial number.
        if(number==1){ // Check if the number is 1.
            return; // If the number is 1, exit the main method.
        }
        else{ // If the number is not 1.
            for(int i = number - 1; i >= 0; i--){ // Initialize a for loop, starting from number - 1 and decrementing to 0.
                System.out.println(" "+i+" "); // Print the current value of i.
            }
        }
    }
}