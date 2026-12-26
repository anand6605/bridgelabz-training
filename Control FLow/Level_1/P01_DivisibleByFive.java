import java.util.Scanner;

// Class to check if a number is divisible by 5
class P01_DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Prompt user and read the integer number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5 and store result in boolean variable
        boolean isDivisible = (number % 5 == 0);

        // Display the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        // Close Scanner stream
        input.close();
    }
}
