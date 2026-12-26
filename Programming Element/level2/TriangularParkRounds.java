package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Computes how many rounds an athlete must run around a triangular park to complete 5 km.
 */
public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 (in meters): ");
        double side3 = input.nextDouble();

        double targetDistanceMeters = 5000.0;
        double perimeter = side1 + side2 + side3;
        double totalRounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + 
                           totalRounds + " to complete 5 km");
        input.close();
    }
}
