package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Finds all factors of a user-input number using a dynamically resizing array.
 */
public class DynamicFactorsFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input and validate positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input. Number must be positive.");
            input.close();
            System.exit(0);
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find factors and resize array if capacity is reached
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }
        }

        // Display all factors
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
