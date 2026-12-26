import java.util.Scanner;

// Class to calculate the power of a number using a while loop
class P14_PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter the base number: ");
        int number = input.nextInt();
        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result and counter
        long result = 1;
        int counter = 0;

        // Loop until counter equals power
        while (counter < power) {
            result *= number;
            counter++;
        }

        // Display the result
        System.out.println(number + " raised to the power " + power + " is: " + result);

        // Close Scanner stream
        input.close();
    }
}
