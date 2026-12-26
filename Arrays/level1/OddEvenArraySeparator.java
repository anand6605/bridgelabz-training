package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Separates odd and even numbers from 1 to N into respective arrays.
 */
public class OddEvenArraySeparator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input and validate Natural Number
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input. Please enter a natural number greater than 0.");
            input.close();
            System.exit(0);
        }

        int arraySize = number / 2 + 1;
        int[] evenNumbers = new int[arraySize];
        int[] oddNumbers = new int[arraySize];
        int evenIndex = 0;
        int oddIndex = 0;

        // Populate odd and even arrays
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers array
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display even numbers array
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
