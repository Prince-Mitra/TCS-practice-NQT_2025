package college;

public class armstrong {
    public static void main(String[] args) {
        int a = 153;
        int n = String.valueOf(a).length();
        int sum = 0;
        int temp = a;
        while (temp != 0) {
            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit, n);
            temp = temp / 10;
        }
        if (sum == a) {
            System.out.println(a + " is an Armstrong number.");
        } else {
            System.out.println(a + " is not an Armstrong number.");
        }
    }
}
