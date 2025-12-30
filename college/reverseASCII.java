package college;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

//Reverse ascii
public class reverseASCII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s = sc.next();
        sc.close();
        ArrayList<Integer> ascii = new ArrayList<>();
        for (char c : s.toCharArray()) {
            ascii.add((int) c);
        }
        Collections.reverse(ascii);
        for (int n : ascii) {
            System.out.print(n + " ");
        }
    }
}
