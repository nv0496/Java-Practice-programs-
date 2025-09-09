import java.util.Scanner;

class DigitsFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Define an array to store the digits with a maximum size of 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int num, rem;
        int count = 0;
        
        // Take user input
        System.out.print("Enter a number: ");
        num = input.nextInt();
        
        // Extract digits from the number
        while (num != 0 && count < maxDigit) {
            rem = num % 10; // Get last digit
            digits[count] = rem;
            num /= 10; // Remove last digit
            count++;
        }
        
        input.close();
        
        if (count == 0) {
            System.out.println("No digits found!");
            return;
        }
        
        // Initialize largest and second largest numbers
        int largest = -1, secondLargest = -1;
        
        // Find the largest and second largest digits
        for (int i = 0; i < count; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        
        // Display results
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + (secondLargest != -1 ? secondLargest : "None"));
    }
}
