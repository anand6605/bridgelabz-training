import java.util.Scanner;

// Class to compute sum of n natural numbers using while loop and compare with formula
class P12_SumNaturalWhileCompare {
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

            // Compute sum using while loop
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Print both results and comparison
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.println("Are both results equal? " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
