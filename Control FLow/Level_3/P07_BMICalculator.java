import java.util.Scanner;

// Class to calculate Body Mass Index (BMI) and determine weight status
class P07_BMICalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read weight in kg and height in cm
        System.out.print("Enter weight in kg: ");
        double weightKg = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        // Convert height from cm to meters
        double heightMeters = heightCm / 100.0;

        // Calculate BMI
        double bmi = weightKg / (heightMeters * heightMeters);

        // Determine weight status based on BMI table
        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display BMI and weight status
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Status: " + status);

        // Close Scanner stream
        input.close();
    }
}
