package college;

import java.util.Scanner;
//Program to convert a binary number to octal

public class binaryToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        sc.close();
        String binary = Integer.toBinaryString(n); // decimal to binary
        int binary_to_deci = Integer.parseInt(binary, 2); // binary to decimal
        String oct = Integer.toOctalString(n); // decimal to octal
        String octal = Integer.toOctalString(binary_to_deci); // binary to octal

        System.out.println(binary);
        System.out.println(binary_to_deci);
        System.out.println(oct);
        System.out.println(octal);

    }
}
