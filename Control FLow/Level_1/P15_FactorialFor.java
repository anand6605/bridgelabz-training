import java.util.Scanner;

// Class to find the factorial of an integer using a for loop
class P15_FactorialFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check if input is a natural number
        if (number >= 1) {
            long factorial = 1;

            // Compute factorial using for loop
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
