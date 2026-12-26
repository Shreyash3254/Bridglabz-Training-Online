package ControlFlow2;

import java.util.Scanner;

import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if (number > 0 && power >= 0) {

            long result = 1;

            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println(number + " raised to power " +
                    power + " is " + result);

        } else {
            System.out.println("Enter a positive number and non-negative power");
        }

        sc.close();
    }
}