package college;

//Nth Fibonacci Number
public class nthFibonacci {
    public static int fibo(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int ans = fibo(n - 1) + fibo(n - 2);
        return ans;
    }

    public static void main(String[] args) {
        int n = 12;
        for (int i = 0; i < n; i++) {
            System.out.print(fibo(i) + " ");
        }

    }
}
