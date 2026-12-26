package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Finds the side length of a square from its user-input perimeter.
 */
public class SquareSideCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();
        int totalSides = 4;
        double sideLength = perimeter / totalSides;

        System.out.println("The length of the side is " + sideLength + 
                           " whose perimeter is " + perimeter);
        input.close();
    }
}
