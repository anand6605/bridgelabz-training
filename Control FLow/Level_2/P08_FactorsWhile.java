import java.util.Scanner;

// Class to find the factors of a number using a while loop
class P08_FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check for positive integer
        if (number >= 1) {
            System.out.println("Factors of " + number + " (excluding itself):");
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
