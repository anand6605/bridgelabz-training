package com.capgemini.training.programmingelement.level1;

/**
 * Calculates Sam's average percentage mark in PCM.
 */
public class SamAverageMarks {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;

        double averagePercent = (double) (mathsMarks + physicsMarks + chemistryMarks) / totalSubjects;

        System.out.println("Sam’s average mark in PCM is " + averagePercent);
    }
}
