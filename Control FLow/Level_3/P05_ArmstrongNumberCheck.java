import java.util.Scanner;

// Class to check if a number is an Armstrong number
class P05_ArmstrongNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Store original number and initialize sum
        int originalNumber = number;
        int sum = 0;

        // Loop while originalNumber is not zero
        while (originalNumber != 0) {
            // Find the last digit
            int digit = originalNumber % 10;
            // Add cube of the digit to sum
            sum += (digit * digit * digit);
            // Remove the last digit
            originalNumber = originalNumber / 10;
        }

        // Check if sum equals original input number
        if (sum == number) {
            System.out.println(number + " is an Armstrong Number.");
        } else {
            System.out.println(number + " is not an Armstrong Number.");
        }

        // Close Scanner stream
        input.close();
    }
}
