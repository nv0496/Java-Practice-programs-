import java.util.Scanner;

class distance {
    public static void main(String[] args) {
        double feet, yards, miles;
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the distance in miles:");
        miles = input.nextDouble();

        yards = 1760 * miles;
        feet = yards / 3;

        System.out.println("The distance in miles is " + miles + 
                           " the distance in feet is " + feet + 
                           " the distance in yards is " + yards + " "); // Changed yard to yards
    }
}