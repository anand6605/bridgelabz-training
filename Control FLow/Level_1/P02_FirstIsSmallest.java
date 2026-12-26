import java.util.Scanner;

// Class to check if the first number is the smallest of three numbers
class P02_FirstIsSmallest {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read three integer values from the user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check if number1 is smaller than both number2 and number3
        boolean isSmallest = (number1 < number2) && (number1 < number3);

        // Display the result
        System.out.println("Is the first number the smallest? " + isSmallest);

        // Close Scanner stream
        input.close();
    }
}
