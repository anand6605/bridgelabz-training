package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes BMI and weight status for multiple individuals using a 2D array for numeric data.
 */
public class TeamBmiCalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for number of persons
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input. Number of persons must be positive.");
            input.close();
            System.exit(0);
        }

        // Column 0: Weight (kg), Column 1: Height (cm), Column 2: BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Take input for weight and height with validation
        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            double height = input.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.err.println("Please enter positive values for weight and height.");
                i--;
                continue;
            }
            personData[i][0] = weight;
            personData[i][1] = height;
        }

        // Calculate BMI and status
        for (int i = 0; i < personData.length; i++) {
            double heightMeters = personData[i][1] / 100.0;
            double bmi = personData[i][0] / (heightMeters * heightMeters);
            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display person data and status
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Person %d -> Weight: %.2f kg, Height: %.2f cm, BMI: %.2f, Status: %s%n",
                              (i + 1), personData[i][0], personData[i][1], personData[i][2], weightStatus[i]);
        }
        input.close();
    }
}
