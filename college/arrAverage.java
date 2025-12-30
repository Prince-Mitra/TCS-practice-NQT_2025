package college;
//Average of all the elements in the array

import java.util.Scanner;

public class arrAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        double avg = (double) sum / n;
        System.out.println("Average: " + avg);
    }
}
