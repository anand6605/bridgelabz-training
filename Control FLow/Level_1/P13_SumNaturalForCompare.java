import java.util.Scanner;

// Class to compute sum of n natural numbers using for loop and compare with formula
class P13_SumNaturalForCompare {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check if it is a natural number
        if (number >= 1) {
            // Compute sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Compute sum using for loop
            int loopSum = 0;
            for (int i = 1; i <= number; i++) {
                loopSum += i;
            }

            // Print both results and comparison
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);
            System.out.println("Are both results equal? " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
