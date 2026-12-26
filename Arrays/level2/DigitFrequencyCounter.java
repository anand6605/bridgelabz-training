package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Counts and displays the frequency of each digit (0-9) in a user-input number using arrays.
 */
public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input and validate non-negative integer
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Invalid input. Number must be non-negative.");
            input.close();
            System.exit(0);
        }

        // Find count of digits
        int count = 0;
        long temp = number;
        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        // Save digits in an array
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Calculate frequency of each digit (0-9)
        int digitRange = 10;
        int[] frequency = new int[digitRange];
        for (int i = 0; i < digits.length; i++) {
            int digit = digits[i];
            frequency[digit]++;
        }

        // Display digit frequencies
        System.out.println("Digit frequencies in " + number + ":");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " -> " + frequency[i] + " time(s)");
            }
        }
        input.close();
    }
}
