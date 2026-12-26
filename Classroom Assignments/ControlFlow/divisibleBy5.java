package ControlFlow;

import java.util.Scanner;

public class divisibleBy5 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num % 5 == 0) {
            System.out.println("yes" );
        } else {
            System.out.println("no" );
        }
    }
}
