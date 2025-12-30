package EY;

import java.util.Arrays;

public class findLargestNumber {
    public static void main(String[] args) {
        int num = 3245338;
        int ans = 0;
        String str = "" + num;
        int[] arr = new int[str.length()];
        for (int i = 0; i < str.length(); i++) {
            arr[i] = (str.charAt(i) - '0');
        }
        Arrays.sort(arr);
        str = "";
        for (int i = arr.length - 1; i >= 0; i--) {
            str = str + arr[i];
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            int digit = arr[i];
            ans = ans * 10 + digit;
        }
        System.out.println(ans);
    }
}
