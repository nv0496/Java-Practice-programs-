import java.util.Scanner;

class checkers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numl, num2, num3;
        System.out.println("Enter the three numbers:");

        numl = input.nextInt();
        num2 = input.nextInt();
        num3 = input.nextInt();

        if ((numl > num3) && (numl > num2)) {
            System.out.println("The greatest number is " + numl + " "); // Changed here
        } else if ((num2 > num3) && (num2 > numl)) {
            System.out.println("The greatest number is " + num2 + " "); // Changed here
        } else {
            System.out.println("The greatest number is " + num3 + " "); // Changed here
        }
    }
}