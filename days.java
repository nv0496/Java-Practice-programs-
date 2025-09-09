import java.util.Scanner;

class days {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object for user input.

        // Display a menu of months and their corresponding day of the week (0-6).
        System.out.println("Months \t Days \n" +
                "1.January \t Sunday(0)\n" +
                "2.February \t Monday(1)\n" +
                "3.March \t Tuesday(2)\n" +
                "4.April \t Wednesday(3)\n" +
                "5.May \t Thursday(4)\n" +
                "6.June \t Friday(5)\n" +
                "7.July \t Saturday(6)\n" +
                "8.August\n" +
                "9.September\n" +
                "10.October\n" +
                "11.November\n" +
                "12.December");

        int m, y, d, m0, y0, d0, x; // Declare variables for month, year, day, and intermediate calculations.

        System.out.println("\nEnter the month:"); // Prompt the user to enter the month.
        m = input.nextInt(); // Read the month from the user.

        System.out.println("Enter the year:"); // Prompt the user to enter the year.
        y = input.nextInt(); // Read the year from the user.

        System.out.println("Enter the day:"); // Prompt the user to enter the day.
        d = input.nextInt(); // Read the day from the user.

        // Calculate y0, part of Zeller's congruence formula.
        y0 = y - (14 - m) / 12;

        // Calculate x, part of Zeller's congruence formula.
        x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate m0, part of Zeller's congruence formula.
        m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate d0, the day of the week (0-6), using Zeller's congruence.
        d0 = (d + x + 31 * m0 / 12) % 7;

        System.out.println("Day of the week: " + d0); // Print the calculated day of the week.
    }
}