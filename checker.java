import java.util.Scanner;
class checker{
    public static void main(String[] args){
        int num1,num2,num3; // Declare three integer variables to store the user's input.
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        System.out.println("Enter the three numbers:"); // Prompt the user to enter three numbers.
        num1=input.nextInt(); // Read the first integer input and store it in num1.
        num2=input.nextInt(); // Read the second integer input and store it in num2.
        num3=input.nextInt(); // Read the third integer input and store it in num3.
        if((num1<num2)&&(num1<num3)){ // Check if num1 is less than both num2 and num3.
            System.out.println("The number "+num1+" is the smallest "); // If num1 is the smallest, print this message.
        }
        else{ // If num1 is not the smallest.
            System.out.println("The number "+num1+" is not the smallest"); // Print this message.
        }
    }
}