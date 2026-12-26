import java.util.Scanner;

// Class to calculate employee bonus based on years of service
class P17_EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define bonus rate constant
        double bonusRate = 0.05;

        // Read salary and years of service from user
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus if years of service is more than 5
        double bonusAmount = 0.0;
        if (yearsOfService > 5) {
            bonusAmount = salary * bonusRate;
        }

        // Print the bonus amount
        System.out.println("The bonus amount is: " + bonusAmount);

        // Close Scanner stream
        input.close();
    }
}
