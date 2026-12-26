package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores and displays the multiplication table (1 to 10) of a given number using an array.
 */
public class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for the number
        System.out.print("Enter a number for multiplication table: ");
        int number = input.nextInt();

        int tableSize = 10;
        int[] multiplicationTable = new int[tableSize];

        // Calculate and store multiplication results from 1 to 10
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            multiplicationTable[i] = number * multiplier;
        }

        // Display the multiplication table from the array
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            System.out.println(number + " * " + multiplier + " = " + multiplicationTable[i]);
        }
        input.close();
    }
}
