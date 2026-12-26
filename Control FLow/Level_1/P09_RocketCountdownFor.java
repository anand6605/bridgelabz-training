import java.util.Scanner;

// Class to count down from a user-input value to 1 using a for loop
class P09_RocketCountdownFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown starting number: ");
        int startValue = input.nextInt();

        // Loop from startValue down to 1
        for (int counter = startValue; counter >= 1; counter--) {
            System.out.println(counter);
        }

        // Close Scanner stream
        input.close();
    }
}
