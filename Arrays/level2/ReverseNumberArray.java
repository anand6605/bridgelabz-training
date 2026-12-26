package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Reverses a user-input number by storing its digits in an array and reversing the array.
 */
public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input and validate non-negative number
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Invalid input. Number must be non-negative.");
            input.close();
            System.exit(0);
        }

        // Count digits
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

        // Save digits in array (from most significant to least significant)
        int[] digits = new int[count];
        temp = number;
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Store elements in reverse order into a new array
        int[] reversedDigits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        // Display the reversed array
        System.out.print("Reversed number: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();
        input.close();
    }
}
