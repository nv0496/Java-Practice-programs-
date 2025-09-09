import java.util.Scanner;
class bonus{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read input from the console.
        int year; // Declare an integer variable to store the years of service.
        double salary; // Declare a double variable to store the salary.
        System.out.println("Enter your years of service:"); // Prompt the user to enter their years of service.
        year=input.nextInt(); // Read the integer input from the user and store it in 'year'.
        if(year>5){ // Check if the years of service are greater than 5.
            System.out.println("Enter the salary:"); // If eligible for bonus, prompt the user to enter their salary.
            salary=input.nextDouble(); // Read the double input from the user and store it in 'salary'.
            salary=salary+(salary*0.05); // Calculate the new salary by adding a 5% bonus.
            System.out.println("The new salary after adding the bonus is: "+salary+" "); // Print the new salary.
        }
        else{ // If the years of service are not greater than 5.
            System.out.println("You are not eligible for getting the bonus:"); // Print a message indicating they are not eligible.
        }
    }
}