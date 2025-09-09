import java.util.Scanner;

class ams {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rem = 0, sumr = 0, num, originalNum; // Added originalNum

        System.out.println("Enter the number:");
        originalNum = input.nextInt(); // Store the original number
        num = originalNum; // Assign originalNum to num for processing

        while (num != 0) {
            rem = num % 10;
            sumr = sumr + (rem * rem * rem);
            num = num / 10;
        }

        if (sumr == originalNum) { // Check after the loop
            System.out.println("The number is an Armstrong number");
			} else {
            System.out.println("The number is not an Armstrong number");
        }}}