package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Dynamically expands the digits array to store all digits of a number and finds the largest and second largest.
 */
public class LargestTwoDigitsDynamicArray {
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

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract all digits, resizing array by +10 when full
        if (number == 0) {
            digits[index++] = 0;
        } else {
            while (number != 0) {
                if (index == maxDigit) {
                    maxDigit += 10;
                    int[] temp = new int[maxDigit];
                    for (int i = 0; i < digits.length; i++) {
                        temp[i] = digits[i];
                    }
                    digits = temp;
                }
                digits[index] = (int) (number % 10);
                number /= 10;
                index++;
            }
        }

        int largest = 0;
        int secondLargest = 0;

        // Find largest and second largest digits
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        input.close();
    }
}
