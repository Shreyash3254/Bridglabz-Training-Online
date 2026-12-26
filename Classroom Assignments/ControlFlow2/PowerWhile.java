package ControlFlow2;

import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if (number > 0 && power >= 0) {

            long result = 1;
            int counter = 0;

            while (counter < power) {

                result = result * number;

                counter++;
            }

            System.out.println(number + " raised to power " +
                    power + " is " + result);

        } else {
            System.out.println("Enter a positive number and non-negative power");
        }

        sc.close();
    }
}