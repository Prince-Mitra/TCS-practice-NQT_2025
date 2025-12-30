package EY;

public class removeOneBag {
    public static int remove(int[] arr) {
        int n = arr.length;
        int div = n - 1;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = arr[i] + sum;
        }
        for (int i = 0; i < n; i++) {
            if ((sum - arr[i]) % div == 0) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        int ans = remove(arr);
        System.out.println("remove bag: " + ans);
    }
}
