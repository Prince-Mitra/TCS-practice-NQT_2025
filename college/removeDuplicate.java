package college;

import java.util.HashMap;

//You are given a string which may or may not contain repetitive letters. You have to
// return the non repetitive count. Sample Input: aaabbbsdeew Sample output:3
public class removeDuplicate {
    public static void main(String[] args) {
        String str = "aaabbbsdeew";
        HashMap<Character, Integer> hs = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!hs.containsKey(c)) {
                hs.put(c, 1);
            } else {
                hs.put(c, hs.get(c) + 1);
            }
        }
        int count = 0;
        for (var entry : hs.keySet()) {
            if (hs.get(entry) > 1) {
                continue;
            } else {
                count++;
            }
        }
        System.out.println(count);
    }
}
