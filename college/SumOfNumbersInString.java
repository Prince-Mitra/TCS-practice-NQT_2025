package college;

import java.util.Scanner;

public class SumOfNumbersInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();
        sc.close();

        int sum = 0;
        String number = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                // Build the current number
                number += ch;
            } else {
                // If a number has ended, add it to sum
                if (!number.isEmpty()) {
                    sum += Integer.parseInt(number);
                    number = "";
                }
            }
        }

        // Add the last number if the string ends with digits
        if (!number.isEmpty()) {
            sum += Integer.parseInt(number);
        }

        System.out.println("Sum of numbers in the string: " + sum);
    }
}
