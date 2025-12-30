package college;

import java.util.Arrays;
import java.util.Scanner;

// Find Second Smallest and Second Largest Element in an array
public class secondSmallestandSecondlarge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        Arrays.sort(arr);
        int secondsmall = arr[1];
        int secondlarge = arr[n - 2];
        System.out.println(secondlarge);
        System.out.println(secondsmall);

    }
}
