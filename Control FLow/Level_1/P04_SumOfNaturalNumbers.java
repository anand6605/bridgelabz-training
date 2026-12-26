import java.util.Scanner;

// Class to check for a natural number and compute the sum of n natural numbers
class P04_SumOfNaturalNumbers {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if the number is a natural number (positive integer >= 1)
        if (number >= 1) {
            // Compute sum using formula n * (n + 1) / 2
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close Scanner stream
        input.close();
    }
}
