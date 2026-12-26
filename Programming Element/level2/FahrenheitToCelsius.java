package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts temperature from Fahrenheit to Celsius.
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32.0) * 5.0 / 9.0;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
        input.close();
    }
}
