import java.util.Scanner;

// Class to count the number of digits in an integer
class P06_CountDigits {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Handle 0 edge case and initialize count
        int tempNumber = number;
        int count = 0;

        if (tempNumber == 0) {
            count = 1;
        } else {
            while (tempNumber != 0) {
                tempNumber = tempNumber / 10;
                count++;
            }
        }

        // Display digit count
        System.out.println("The number of digits in " + number + " is: " + count);

        // Close Scanner stream
        input.close();
    }
}
