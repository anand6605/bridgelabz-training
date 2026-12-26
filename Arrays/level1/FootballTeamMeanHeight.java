package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Calculates the mean height of 11 football players using an array.
 */
public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        // Input height for each player and validate positive values
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height for player " + (i + 1) + ": ");
            double height = input.nextDouble();
            if (height <= 0) {
                System.err.println("Invalid height. Please enter a positive value.");
                i--;
                continue;
            }
            heights[i] = height;
            sum += heights[i];
        }

        // Compute and display mean height
        double meanHeight = sum / heights.length;
        System.out.println("The mean height of the football team is " + meanHeight);
        input.close();
    }
}
