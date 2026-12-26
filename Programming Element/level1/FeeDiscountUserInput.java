package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Computes discount amount and final fee from user-input fee and discount percentage.
 */
public class FeeDiscountUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee (INR): ");
        double fee = input.nextDouble();

        System.out.print("Enter university discount percentage: ");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount + 
                           " and final discounted fee is INR " + finalFee);
        input.close();
    }
}
