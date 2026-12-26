package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Computes the maximum number of handshakes among N students.
 */
public class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("The maximum number of possible handshakes is " + maxHandshakes);
        input.close();
    }
}
