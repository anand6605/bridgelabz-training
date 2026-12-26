import java.util.Scanner;

// Class to find the sum of numbers entered by the user until 0 is entered
class P10_SumUntilZero {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total sum variable to 0.0
        double total = 0.0;

        // Read the first number from the user
        System.out.print("Enter a number (0 to stop): ");
        double userInput = input.nextDouble();

        // Continue looping until the user enters 0
        while (userInput != 0) {
            total += userInput;
            System.out.print("Enter a number (0 to stop): ");
            userInput = input.nextDouble();
        }

        // Display the final total
        System.out.println("The total sum is " + total);

        // Close Scanner stream
        input.close();
    }
}
