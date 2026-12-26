import java.util.Scanner;

// Class to check whether a person is eligible to vote
class P05_VotingEligibility {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read age from the user
        System.out.print("Enter the person's age: ");
        int age = input.nextInt();

        // Check voting eligibility (age >= 18)
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close Scanner stream
        input.close();
    }
}
