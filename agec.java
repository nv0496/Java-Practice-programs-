import java.util.Scanner;
class agec{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        int age; // Declare an integer variable to store the user's age.
        System.out.println("Enter your age:"); // Prompt the user to enter their age.
        age=input.nextInt(); // Read the integer input from the user and store it in the 'age' variable.
        if(age>=18){ // Check if the age is greater than or equal to 18.
            System.out.println("You are eligible to vote:"); // If the age is 18 or older, print this message.
        }
        else{ // If the age is less than 18.
            System.out.println("You are not eligible to vote:"); // Print this message.
        }
    }
}