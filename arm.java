import java.util.Scanner;

public class arm { // Class definition starts here

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Corrected typo

        int ar1[] = new int[4];

        for (int i = 0; i < 4; i++) { // Corrected for loop syntax
            System.out.println("Enter the " + (i + 1) + " element of the array:");
            ar1[i] = input.nextInt();
        }

        for (int i = 0; i < 4; i++) { // Corrected for loop syntax
            if (ar1[i] == 0) {
                System.out.println("The number is zero");
            } else if (ar1[i] > 0) {
                if (ar1[i] % 2 == 0) {
                    System.out.println("The number is positive and even");
                } else {
                    System.out.println("The number is positive and odd");
                }
            } else {
                System.out.println("The number is negative");
            }
        }

        if (ar1[3] == ar1[0]) { // Corrected index from 4 to 3
            System.out.println("The last and first element is equal"); // Corrected typo
        } else {
            if (ar1[3] < ar1[0]) { // Corrected index from 4 to 3
                System.out.println("The fourth element is lesser than the first");
            } else {
                System.out.println("The first element is lesser than the fourth");
            }
        }
    }
}