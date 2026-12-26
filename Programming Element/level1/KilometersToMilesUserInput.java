package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts user-provided distance in kilometers to miles.
 */
public class KilometersToMilesUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();
        double milesPerKm = 1.6;
        double totalMiles = km / milesPerKm;

        System.out.println("The total miles is " + totalMiles + " mile for the given " + km + " km");
        input.close();
    }
}
