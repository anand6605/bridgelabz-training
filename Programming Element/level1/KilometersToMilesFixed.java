package com.capgemini.training.programmingelement.level1;

/**
 * Converts a fixed distance of 10.8 kilometers to miles.
 */
public class KilometersToMilesFixed {
    public static void main(String[] args) {
        double distanceKm = 10.8;
        double kmToMilesFactor = 1.6;
        double distanceMiles = distanceKm * kmToMilesFactor;

        System.out.println("The distance " + distanceKm + " km in miles is " + distanceMiles);
    }
}
