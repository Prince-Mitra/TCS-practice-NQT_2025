package college;
//Count occurence of negative numbers in an array

import java.util.Scanner;

public class countNegetive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array length: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array element");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        int count = 0;
        for (int i : arr) {
            if (i < 0) {
                count++;
            }
        }
        System.out.println("Total negetive number: " + count);
    }
}
