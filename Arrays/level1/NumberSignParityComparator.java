package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Checks sign and parity of 5 user-input numbers and compares the first and last elements.
 */
public class NumberSignParityComparator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int arraySize = 5;
        int[] numbers = new int[arraySize];

        // Take user input for 5 numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check positive/negative/zero and even/odd for positive numbers
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];
            if (currentNumber > 0) {
                if (currentNumber % 2 == 0) {
                    System.out.println(currentNumber + " is positive and even.");
                } else {
                    System.out.println(currentNumber + " is positive and odd.");
                }
            } else if (currentNumber < 0) {
                System.out.println(currentNumber + " is negative.");
            } else {
                System.out.println(currentNumber + " is zero.");
            }
        }

        // Compare first and last elements
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];

        if (firstElement == lastElement) {
            System.out.println("First element (" + firstElement + ") is equal to last element (" + lastElement + ").");
        } else if (firstElement > lastElement) {
            System.out.println("First element (" + firstElement + ") is greater than last element (" + lastElement + ").");
        } else {
            System.out.println("First element (" + firstElement + ") is less than last element (" + lastElement + ").");
        }
        input.close();
    }
}
