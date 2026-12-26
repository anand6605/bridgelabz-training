import java.util.Scanner;

// Class to check if a year is a Leap Year using multiple if-else statements
class P01_LeapYearMultipleIfElse {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read year from user
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check Gregorian calendar validity
        if (year < 1582) {
            System.out.println("Year must be 1582 or later (Gregorian calendar).");
        } else {
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        }

        // Close Scanner stream
        input.close();
    }
}
