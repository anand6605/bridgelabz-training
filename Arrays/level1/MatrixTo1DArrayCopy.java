package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Reads a 2D matrix from user input and copies its elements into a 1D array.
 */
public class MatrixTo1DArrayCopy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for rows and columns and validate
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions. Rows and columns must be positive.");
            input.close();
            System.exit(0);
        }

        int[][] matrix = new int[rows][columns];

        // Read elements into the 2D array
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy 2D elements into 1D array
        int[] flatArray = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                flatArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display 1D array elements
        System.out.print("1D Array elements: ");
        for (int i = 0; i < flatArray.length; i++) {
            System.out.print(flatArray[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
