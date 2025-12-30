package college;

import java.util.Scanner;

public class CommonSubsequenceCount {

    // Function to count number of common subsequences
    public static int countCommonSubseq(String X, String Y) {
        int m = X.length();
        int n = Y.length();
        
        // dp[i][j] stores count of common subsequences in X[0..i-1] and Y[0..j-1]
        int[][] dp = new int[m + 1][n + 1];
        
        // Initialize: empty string common subsequence count is 1
        for (int i = 0; i <= m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = 1;
        }
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1] - dp[i - 1][j - 1];
                }
            }
        }
        
        // Subtract 1 to exclude empty subsequence
        return dp[m][n] - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string:");
        String str1 = sc.nextLine();
        System.out.println("Enter second string:");
        String str2 = sc.nextLine();
        sc.close();
        
        int result = countCommonSubseq(str1, str2);
        System.out.println("Number of common subsequences: " + result);
    }
}
