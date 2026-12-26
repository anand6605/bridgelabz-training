import java.util.Scanner;

// Class to check if a number is a Harshad Number
class P08_HarshadNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize sum and temp variable
        int tempNumber = number;
        int sum = 0;

        // Extract digits and compute their sum
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            sum += digit;
            tempNumber = tempNumber / 10;
        }

        // Check if number is divisible by sum of digits
        if (sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number.");
        } else {
            System.out.println(number + " is not a Harshad Number.");
        }

        // Close Scanner stream
        input.close();
    }
}
