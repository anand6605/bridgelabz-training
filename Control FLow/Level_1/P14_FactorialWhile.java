import java.util.Scanner;

// Class to find the factorial of an integer using a while loop
class P14_FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if input is a positive integer
        if (number >= 1) {
            long factorial = 1;
            int counter = 1;

            // Compute factorial using while loop
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
