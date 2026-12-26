import java.util.Scanner;

// Class to count down from a user-input value to 1 using a while loop
class P08_RocketCountdownWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Loop until counter drops below 1
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close Scanner stream
        input.close();
    }
}
