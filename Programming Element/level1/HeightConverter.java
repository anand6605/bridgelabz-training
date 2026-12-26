package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts height in centimeters into feet and remaining inches.
 */
public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height in cm: ");
        double heightCm = input.nextDouble();

        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        double totalInches = heightCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + heightCm + 
                           " while in feet is " + feet + " and inches is " + remainingInches);
        input.close();
    }
}
