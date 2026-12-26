package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Computes total income by adding user-input salary and bonus.
 */
public class TotalIncomeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary (INR): ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus (INR): ");
        double bonus = input.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + 
                           ". Hence Total Income is INR " + totalIncome);
        input.close();
    }
}
