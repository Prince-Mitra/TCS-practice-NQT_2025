package college;

import java.util.Scanner;

public class LexicographicRank {

    static int factorial(int n) {
        int fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    static int findRank(String s) {
        int n = s.length();
        int rank = 0;

        for (int i = 0; i < n; i++) {

            // Count characters smaller than s[i] to the right
            int smaller = 0;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(j) < s.charAt(i)) {
                    smaller++;
                }
            }

            // Add contribution
            rank += smaller * factorial(n - i - 1);
        }

        return rank + 1; // Rank starts from 1
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.next();

        int rank = findRank(s);

        System.out.println("Lexicographic Rank: " + rank);
        sc.close();
    }
}
