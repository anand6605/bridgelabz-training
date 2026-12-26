package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Computes the area of a triangle in square inches and square centimeters.
 */
public class TriangleAreaCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of triangle (in inches): ");
        double baseInches = input.nextDouble();

        System.out.print("Enter height of triangle (in inches): ");
        double heightInches = input.nextDouble();

        double cmPerInch = 2.54;
        double areaSqInches = 0.5 * baseInches * heightInches;
        double areaSqCm = areaSqInches * cmPerInch * cmPerInch;

        System.out.println("The Area of the triangle in sq in is " + areaSqInches + 
                           " and sq cm is " + areaSqCm);
        input.close();
    }
}
