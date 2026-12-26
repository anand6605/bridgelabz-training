import java.util.Scanner;

// Class to calculate the power of a number using a for loop
class P12_PowerFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter the base number (positive integer): ");
        int number = input.nextInt();
        System.out.print("Enter the power (positive integer): ");
        int power = input.nextInt();

        // Validate positive integers
        if (number > 0 && power >= 0) {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to the power " + power + " is: " + result);
        } else {
            System.out.println("Please enter valid positive integers.");
        }

        // Close Scanner stream
        input.close();
    }
}
