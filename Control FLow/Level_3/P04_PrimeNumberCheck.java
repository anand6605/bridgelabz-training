import java.util.Scanner;

// Class to check if a given number is a prime number
class P04_PrimeNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Prime check applies for numbers greater than 1
        boolean isPrime = (number > 1);

        // Loop from 2 to number - 1 to check for divisors
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        // Display the result
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }

        // Close Scanner stream
        input.close();
    }
}
