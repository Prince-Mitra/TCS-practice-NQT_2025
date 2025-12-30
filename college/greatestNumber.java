package college;
//FIND THE GREATEST NUMBER IN A TEAM ID. Sample Imput: 546825. Sample

//Output:8

public class greatestNumber {
    public static void main(String[] args) {
        String str = "546825";
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int digit = c - '0';
            max = Math.max(max, digit);
        }
        System.out.println(max);
    }
}
