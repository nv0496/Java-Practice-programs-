import java.util.Scanner;
class fact{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        int num,i=1,prod=1; // Declare and initialize variables.
        System.out.println("Enter the integer:"); // Prompt the user to enter an integer.
        num=input.nextInt(); // Read the integer input and store it in 'num'.
        if(num>0){ // Check if the number is positive.
            if(num==1){ // Check if the number is 1.
                System.out.println("The factorial is 1"); // If the number is 1, the factorial is 1.
            }
            else{ // If the number is greater than 1.
                while(i<=num){ // Start a while loop that continues as long as 'i' is less than or equal to 'num'.
                    prod=prod*i; // Multiply 'prod' by the current value of 'i'.
                    i=i+1; // Increment 'i'.
                }
            }
        }
        System.out.println("The factorial of "+num+" is "+prod+" "); // Print the calculated factorial.
    }
}