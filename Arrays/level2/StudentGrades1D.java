package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes percentage and grade for students in Physics, Chemistry, and Maths using 1D arrays.
 */
public class StudentGrades1D {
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

        double[] physicsMarks = new double[studentCount];
        double[] chemistryMarks = new double[studentCount];
        double[] mathsMarks = new double[studentCount];
        double[] percentages = new double[studentCount];
        char[] grades = new char[studentCount];
        int totalSubjects = 3;

        // Input marks with validation
        for (int i = 0; i < studentCount; i++) {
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

            physicsMarks[i] = physics;
            chemistryMarks[i] = chemistry;
            mathsMarks[i] = maths;
        }

        // Calculate percentage and grade
        for (int i = 0; i < studentCount; i++) {
            double percent = (physicsMarks[i] + chemistryMarks[i] + mathsMarks[i]) / totalSubjects;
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
        for (int i = 0; i < studentCount; i++) {
            System.out.printf("Student %d -> Physics: %.1f, Chemistry: %.1f, Maths: %.1f | Percentage: %.2f%% | Grade: %c%n",
                              (i + 1), physicsMarks[i], chemistryMarks[i], mathsMarks[i], percentages[i], grades[i]);
        }
        input.close();
    }
}
