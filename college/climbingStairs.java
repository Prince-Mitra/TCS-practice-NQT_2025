package college;
//Climbing stairs to reach the top

public class climbingStairs {
    public static int climb(int n) {
        if (n <= 2) {
            return n;
        }

        int f = 1;
        int s = 2;
        int t = 0;
        for (int i = 3; i <= n; i++) {
            t = f + s;
            f = s;
            s = t;
        }
        return s;
    }

    public static void main(String[] args) {
        int n = 6;
        int ans = climb(n);
        System.out.println("Total steps: " + ans);
    }
}

// f = 1
// s = 2
// Loop:
// i = 3 → t = 1 + 2 = 3
//          f = 2, s = 3
// i = 4 → t = 2 + 3 = 5
//          f = 3, s = 5
// i = 5 → t = 3 + 5 = 8
//          f = 5, s = 8
// i = 6 → t = 5 + 8 = 13
//          f = 8, s = 13
