import java.util.Scanner;
class addia{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        double total=0.0,num=1.0; // Initialize 'total' to 0.0 and 'num' to 1.0.
        while(true){ // Start an infinite loop.
            System.out.println("Enter the number:"); // Prompt the user to enter a number.
            num=input.nextDouble(); // Read the double input from the user and store it in 'num'.
            if((num!=0)&&(num>0)){ // Check if 'num' is not 0 and is greater than 0.
                total=total+num; // If 'num' meets the conditions, add it to 'total'.
            }
            else{ // If 'num' is 0 or negative.
                break; // Exit the loop.
            }
        }
        System.out.println("The total is "+total+" "); // Print the final 'total' after the loop ends.
    }
}