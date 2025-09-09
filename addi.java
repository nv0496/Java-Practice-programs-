import java.util.Scanner;
class addi{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        double total=0.0,num=1.0; // Initialize 'total' to 0.0 and 'num' to 1.0.
        while(num!=0){ // Start a loop that continues as long as 'num' is not equal to 0.
            System.out.println("Enter the number:"); // Prompt the user to enter a number.
            num=input.nextDouble(); // Read the double input from the user and store it in 'num'.
            total=total+num; // Add the current 'num' to the 'total'.
        }
        System.out.println("The total is "+total+" "); // Print the final 'total' after the loop ends (when 'num' is 0).
    }
}