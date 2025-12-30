package college;
//Count frequency of each element in the array
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class FrequencyHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        // Create a HashMap to store frequency
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int num : arr) {
            // If number is already present, increment count, else put 1
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Print frequencies
        System.out.println("Element | Frequency");
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println("   " + entry.getKey() + "    |    " + entry.getValue());
        }
    }
}

