package ControlFlow3;
import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        double percentage = (physics + chemistry + maths) / 3;

        System.out.println("Average Mark: " + percentage);

        if (percentage >= 90 && percentage <= 100) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Excellent");

        } else if (percentage >= 80) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Very Good");

        } else if (percentage >= 70) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Good");

        } else if (percentage >= 60) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Average");

        } else if (percentage >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Pass");

        } else if (percentage >= 0) {
            System.out.println("Grade: F");
            System.out.println("Remarks: Fail");

        } else {
            System.out.println("Invalid marks");
        }

        sc.close();
    }
}