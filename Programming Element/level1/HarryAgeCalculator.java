package com.capgemini.training.programmingelement.level1;

/**
 * Computes Harry's age in 2024 based on his birth year.
 */
public class HarryAgeCalculator {
    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}
