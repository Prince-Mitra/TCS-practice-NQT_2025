package college;

import java.util.Scanner;

//Program to find the Roots of a Quadratic Equation
public class findRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a:");
        double a = sc.nextInt();
        System.out.println("Enter b:");
        double b = sc.nextInt();
        System.out.println("Enter c");
        double c = sc.nextInt();
        double d = b * b - 4 * a * c;
        if (d > 0) {
            System.out.println("Real and Distinct Roots:");
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Root 1 = " + r1);
            System.out.println("Root 2 = " + r2);

        } else if (d == 0) {
            System.out.println("Real and Equal Roots:");
            double r = -b / (2 * a);
            System.out.println("Root = " + r);

        } else {
            System.out.println("Imaginary Roots:");
            double real = -b / (2 * a);
            double imag = Math.sqrt(-d) / (2 * a);
            System.out.println("Root 1 = " + real + " + " + imag + "i");
            System.out.println("Root 2 = " + real + " - " + imag + "i");
        }

        sc.close();

    }
}
