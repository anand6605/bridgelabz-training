package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes percentage and grade for students using a 2D array to store Physics, Chemistry, and Maths marks.
 */
public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for number of students
        System.out.print("Enter number of students: ");
        int studentCount = input.nextInt();

        if (studentCount <= 0) {
            System.err.println("Invalid student count. Must be positive.");
            input.close();
            System.exit(0);
        }

        int totalSubjects = 3;
        // Column 0: Physics, Column 1: Chemistry, Column 2: Maths
        double[][] marks = new double[studentCount][totalSubjects];
        double[] percentages = new double[studentCount];
        char[] grades = new char[studentCount];

        // Input marks into 2D array with validation
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks (0-100) for Student " + (i + 1) + ":");
            System.out.print("Physics: ");
            double physics = input.nextDouble();
            System.out.print("Chemistry: ");
            double chemistry = input.nextDouble();
            System.out.print("Maths: ");
            double maths = input.nextDouble();

            if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100 || maths < 0 || maths > 100) {
                System.err.println("Invalid marks. Please enter positive values between 0 and 100.");
                i--;
                continue;
            }

            marks[i][0] = physics;
            marks[i][1] = chemistry;
            marks[i][2] = maths;
        }

        // Calculate percentage and grade from 2D array
        for (int i = 0; i < marks.length; i++) {
            double sum = 0.0;
            for (int j = 0; j < marks[i].length; j++) {
                sum += marks[i][j];
            }
            double percent = sum / totalSubjects;
            percentages[i] = percent;

            if (percent >= 80.0) {
                grades[i] = 'A';
            } else if (percent >= 70.0) {
                grades[i] = 'B';
            } else if (percent >= 60.0) {
                grades[i] = 'C';
            } else if (percent >= 50.0) {
                grades[i] = 'D';
            } else if (percent >= 40.0) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }

        // Display marks, percentage, and grade
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Student %d -> Physics: %.1f, Chemistry: %.1f, Maths: %.1f | Percentage: %.2f%% | Grade: %c%n",
                              (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }
        input.close();
    }
}
