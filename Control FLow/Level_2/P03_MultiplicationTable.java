import java.util.Scanner;

// Class to find the multiplication table of a number from 6 to 9
class P03_MultiplicationTable {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print multiplication table from 6 to 9 using for loop
        for (int i = 6; i <= 9; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }

        // Close Scanner stream
        input.close();
    }
}
