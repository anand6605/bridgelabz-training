import java.util.Scanner;

// Class to find the sum of numbers until the user enters 0 or a negative number
class P11_SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total sum variable to 0.0
        double total = 0.0;

        // Infinite while loop terminated using break statement
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double userInput = input.nextDouble();

            // Break if user enters 0 or a negative number
            if (userInput <= 0) {
                break;
            }

            // Add valid positive number to total
            total += userInput;
        }

        // Display the final total
        System.out.println("The total sum is " + total);

        // Close Scanner stream
        input.close();
    }
}
