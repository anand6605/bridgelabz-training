import java.util.Scanner;

// Class to find all multiples of a number below 100 using a for loop
class P11_MultiplesBelow100For {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Validate input range
        if (number > 0 && number < 100) {
            System.out.println("Multiples of " + number + " below 100:");
            // Loop backward from 100 down to 1
            for (int i = 100; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner stream
        input.close();
    }
}
