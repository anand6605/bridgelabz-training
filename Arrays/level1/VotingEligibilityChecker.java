package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Checks whether each of the 10 students in a class is eligible to vote based on age.
 */
public class VotingEligibilityChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalStudents = 10;
        int votingAge = 18;
        int[] studentAges = new int[totalStudents];

        // Take user input for all student ages
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            studentAges[i] = input.nextInt();
        }

        // Loop through the array and validate/check voting eligibility
        for (int i = 0; i < studentAges.length; i++) {
            int currentAge = studentAges[i];
            if (currentAge < 0) {
                System.err.println("Invalid age: " + currentAge);
            } else if (currentAge >= votingAge) {
                System.out.println("The student with the age " + currentAge + " can vote.");
            } else {
                System.out.println("The student with the age " + currentAge + " cannot vote.");
            }
        }
        input.close();
    }
}
