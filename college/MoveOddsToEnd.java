package college;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MoveOddsToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample input
        System.out.println("Enter elements of the list (separated by spaces):");
        String input = sc.nextLine();
        sc.close();

        // Convert input string to a list of integers
        String[] inputArray = input.split(" ");
        List<Integer> list = new ArrayList<>();

        for (String s : inputArray) {
            list.add(Integer.parseInt(s));
        }

        // List to store even numbers
        List<Integer> evenList = new ArrayList<>();
        // List to store odd numbers
        List<Integer> oddList = new ArrayList<>();

        // Separate even and odd numbers
        for (int num : list) {
            if (num % 2 == 0) {
                evenList.add(num); // Even number
            } else {
                oddList.add(num); // Odd number
            }
        }

        // Combine the lists: even numbers first, followed by odd numbers
        evenList.addAll(oddList);

        System.out.println("Output: " + evenList);
    }
}
