package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes BMI and weight status for multiple individuals using separate 1D arrays.
 */
public class TeamBmiCalculator1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for number of persons
        System.out.print("Enter number of persons: ");
        int personCount = input.nextInt();

        if (personCount <= 0) {
            System.err.println("Invalid input. Number of persons must be positive.");
            input.close();
            System.exit(0);
        }

        double[] weights = new double[personCount];
        double[] heightsCm = new double[personCount];
        double[] bmiValues = new double[personCount];
        String[] weightStatuses = new String[personCount];

        // Take weight and height input with validation
        for (int i = 0; i < personCount; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            double height = input.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.err.println("Weight and height must be positive. Please enter again.");
                i--;
                continue;
            }
            weights[i] = weight;
            heightsCm[i] = height;
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personCount; i++) {
            double heightMeters = heightsCm[i] / 100.0;
            double bmi = weights[i] / (heightMeters * heightMeters);
            bmiValues[i] = bmi;

            if (bmi <= 18.4) {
                weightStatuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatuses[i] = "Overweight";
            } else {
                weightStatuses[i] = "Obese";
            }
        }

        // Display results
        for (int i = 0; i < personCount; i++) {
            System.out.printf("Person %d -> Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                              (i + 1), heightsCm[i], weights[i], bmiValues[i], weightStatuses[i]);
        }
        input.close();
    }
}
