package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Populates a String array with FizzBuzz results from 0 to N and displays each position.
 */
public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input and validate positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input. Please enter a positive integer.");
            input.close();
            System.exit(0);
        }

        String[] fizzBuzzResults = new String[number + 1];

        // Populate FizzBuzz array
        for (int i = 0; i < fizzBuzzResults.length; i++) {
            if (i == 0) {
                fizzBuzzResults[i] = String.valueOf(i);
            } else if (i % 3 == 0 && i % 5 == 0) {
                fizzBuzzResults[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                fizzBuzzResults[i] = "Fizz";
            } else if (i % 5 == 0) {
                fizzBuzzResults[i] = "Buzz";
            } else {
                fizzBuzzResults[i] = String.valueOf(i);
            }
        }

        // Print results for each index position
        for (int i = 1; i < fizzBuzzResults.length; i++) {
            System.out.println("Position " + i + " = " + fizzBuzzResults[i]);
        }
        input.close();
    }
}
