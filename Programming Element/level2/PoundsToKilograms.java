package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms.
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPounds = input.nextDouble();

        double poundsPerKg = 2.2;
        double weightKg = weightPounds / poundsPerKg;

        System.out.println("The weight of the person in pound is " + weightPounds + 
                           " and in kg is " + weightKg);
        input.close();
    }
}
