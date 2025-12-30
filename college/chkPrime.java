package college;
//A bill amount to be taken as input, then find the prime numbers from it and print the sum

//of prime numbers

import java.util.Scanner;

public class chkPrime {
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter bill amount");
        int b = sc.nextInt();
        int sum = 0;
        String str = Integer.toString(b);
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int digit = c - '0';
            if (isPrime(digit)) {
                sum = sum + digit;
            }
        }
        System.out.println("Prime number sum: " + sum);
        sc.close();
    }
}
