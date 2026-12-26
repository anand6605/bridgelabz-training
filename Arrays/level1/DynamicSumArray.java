package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores up to 10 positive numbers in an array until 0 or a negative number is entered, then computes their sum.
 */
public class DynamicSumArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maxCapacity = 10;
        double[] values = new double[maxCapacity];
        double total = 0.0;
        int index = 0;

        // Read numbers until 0/negative or array capacity reached
        while (true) {
            if (index == maxCapacity) {
                break;
            }
            System.out.print("Enter a positive number (or <= 0 to stop): ");
            double entry = input.nextDouble();

            if (entry <= 0) {
                break;
            }
            values[index] = entry;
            index++;
        }

        // Calculate total and display stored numbers
        System.out.print("Entered numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(values[i] + " ");
            total += values[i];
        }
        System.out.println("\nTotal sum: " + total);
        input.close();
    }
}
