import java.util.Scanner;

class DigitFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Take user input
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        // Define an array to store the frequency of digits (0-9)
        int[] frequency = new int[10];
        
        // Find the frequency of each digit
        while (num != 0) {
            int digit = num % 10; // Extract last digit
            frequency[digit]++; // Increment frequency count
            num /= 10; // Remove last digit
        }
        
        input.close();
        
        // Display the frequency of each digit
        System.out.println("Digit Frequency:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i]);
            }
        }
    }
}
