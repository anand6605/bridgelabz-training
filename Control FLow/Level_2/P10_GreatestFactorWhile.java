import java.util.Scanner;

// Class to find the greatest factor of a number besides itself using a while loop
class P10_GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize greatestFactor and counter
        int greatestFactor = 1;
        int counter = number - 1;

        // Loop backward until counter equals 1
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Display the greatest factor
        System.out.println("The greatest factor of " + number + " besides itself is: " + greatestFactor);

        // Close Scanner stream
        input.close();
    }
}
