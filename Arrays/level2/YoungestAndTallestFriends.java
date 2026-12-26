package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony using arrays.
 */
public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] friendNames = {"Amar", "Akbar", "Anthony"};
        int count = friendNames.length;
        int[] ages = new int[count];
        double[] heights = new double[count];

        // Input age and height for each friend with validation
        for (int i = 0; i < count; i++) {
            System.out.print("Enter age for " + friendNames[i] + ": ");
            int age = input.nextInt();
            System.out.print("Enter height (in cm) for " + friendNames[i] + ": ");
            double height = input.nextDouble();

            if (age <= 0 || height <= 0) {
                System.err.println("Invalid age or height. Please enter positive values.");
                i--;
                continue;
            }
            ages[i] = age;
            heights[i] = height;
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        // Find youngest and tallest
        for (int i = 1; i < count; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend is " + friendNames[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend is " + friendNames[tallestIndex] + " (Height: " + heights[tallestIndex] + " cm)");
        input.close();
    }
}
