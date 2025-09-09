import java.util.Scanner;
class track{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); // Create a Scanner object to read user input.
        int side1,side2,side3,rounds; // Declare integer variables to store the lengths of the triangle's sides and the number of rounds.
        System.out.println("Enter the length of the 3 sides of the triangle in m:"); // Prompt the user to enter the lengths of the triangle's sides.
        side1=input.nextInt(); // Read the first side length from the user.
        side2=input.nextInt(); // Read the second side length from the user.
        side3=input.nextInt(); // Read the third side length from the user.
        rounds=5000/(side1+side2+side3); // Calculate the number of rounds by dividing 5000 meters (5 km) by the perimeter of the triangle.
        System.out.println("The number of rounds the athlete will run is "+rounds+" to complete 5km"); // Display the calculated number of rounds.
    }
}