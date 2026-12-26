import java.util.Scanner;

// Class to check whether a number is positive, negative, or zero
class P06_NumberSignCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Determine the sign of the number
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        // Close Scanner stream
        input.close();
    }
}
