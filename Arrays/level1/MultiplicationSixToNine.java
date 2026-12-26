package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores and prints the multiplication results of a given number from 6 to 9.
 */
public class MultiplicationSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for the number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int startMultiplier = 6;
        int endMultiplier = 9;
        int rangeSize = endMultiplier - startMultiplier + 1;
        int[] multiplicationResult = new int[rangeSize];

        // Compute multiplication from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }
        input.close();
    }
}
