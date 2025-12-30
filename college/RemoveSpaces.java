package college;

import java.util.Scanner;

public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();
        sc.close();

        // Remove all spaces
        String noSpaces = str.replace(" ", "");

        System.out.println("String without spaces: " + noSpaces);
    }
}
