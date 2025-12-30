package college;

//Return the number trailing zero's in a factorial of a given number
public class trailingZerosFactorial {
    public static void main(String[] args) {
        int n = 10;
        int res = 0;
        for (int i = 5; i <= n; i*=5) {
            res = res + n / i;
        }
        System.out.println("Total zeros in " + n + " factorial: " + res);
    }
}
// dry run---
// for (int i = 5; i <= n; i *= 5) {
//     res = res + n / i;
// }


// i takes powers of 5: 5, 25, 125, …

// n / i counts how many multiples of that power of 5 are in n!.

// Summing them gives total number of trailing zeros.

// 🔹 Example for n = 10

// i = 5 → 10 / 5 = 2 → add 2 to res

// i = 25 → 10 / 25 = 0 → loop stops

// Result: res = 2 ✅

// Matches 10! = 3628800 → 2 trailing zeros.